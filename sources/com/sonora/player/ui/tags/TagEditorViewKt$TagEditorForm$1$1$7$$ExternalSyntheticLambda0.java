package com.sonora.player.ui.tags;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TagEditorModel f$0;

    public /* synthetic */ TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0(TagEditorModel tagEditorModel, int i) {
        this.$r8$classId = i;
        this.f$0 = tagEditorModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String it = (String) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.values.put(TagEditorField.comment, it);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f$0.writeToFiles$delegate.setValue(bool);
                break;
            case 2:
                String it2 = (String) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                this.f$0.values.put(TagEditorField.lyrics, it2);
                break;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                this.f$0.editPerSongFields$delegate.setValue(bool2);
                break;
        }
        return Unit.INSTANCE;
    }
}
