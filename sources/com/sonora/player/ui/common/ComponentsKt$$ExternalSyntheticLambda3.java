package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class ComponentsKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ Modifier f$1;
    public final /* synthetic */ float f$2;
    public final /* synthetic */ float f$3;
    public final /* synthetic */ boolean f$4;
    public final /* synthetic */ String f$5;
    public final /* synthetic */ int f$6;
    public final /* synthetic */ int f$7;

    public /* synthetic */ ComponentsKt$$ExternalSyntheticLambda3(String str, Modifier modifier, float f, float f2, boolean z, String str2, int i, int i2) {
        this.f$0 = str;
        this.f$1 = modifier;
        this.f$2 = f;
        this.f$3 = f2;
        this.f$4 = z;
        this.f$5 = str2;
        this.f$6 = i;
        this.f$7 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                String str = this.f$5;
                int i = this.f$7;
                String str2 = this.f$0;
                ComponentsKt.m686ArtworkView1yyLQnY(this.f$2, this.f$3, updateChangedFlags, i, (ComposerImpl) obj, this.f$1, str2, str, this.f$4);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                boolean z = this.f$4;
                int i2 = this.f$7;
                String str3 = this.f$0;
                Okio.m760RemoteImagejIwJxvA(this.f$2, this.f$3, updateChangedFlags2, i2, (ComposerImpl) obj, this.f$1, str3, this.f$5, z);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ComponentsKt$$ExternalSyntheticLambda3(String str, Modifier modifier, String str2, float f, float f2, boolean z, int i, int i2) {
        this.f$0 = str;
        this.f$1 = modifier;
        this.f$5 = str2;
        this.f$2 = f;
        this.f$3 = f2;
        this.f$4 = z;
        this.f$6 = i;
        this.f$7 = i2;
    }
}
