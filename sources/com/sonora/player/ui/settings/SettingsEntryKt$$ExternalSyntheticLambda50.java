package com.sonora.player.ui.settings;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.FolderRoot;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class SettingsEntryKt$$ExternalSyntheticLambda50 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;
    public final /* synthetic */ FolderRoot f$1;

    public /* synthetic */ SettingsEntryKt$$ExternalSyntheticLambda50(Function1 function1, FolderRoot folderRoot, int i) {
        this.$r8$classId = i;
        this.f$0 = function1;
        this.f$1 = folderRoot;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.invoke(this.f$1);
                break;
            case 1:
                this.f$0.invoke(this.f$1);
                break;
            default:
                this.f$0.invoke(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
