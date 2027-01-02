package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class TagEditorViewKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TagEditorModel f$0;
    public final /* synthetic */ List f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ TagEditorViewKt$$ExternalSyntheticLambda6(TagEditorModel tagEditorModel, List list, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = tagEditorModel;
        this.f$1 = list;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Collections.SavingOverlay(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            default:
                Collections.CoverPreview(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
