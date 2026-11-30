package com.sonora.player.ui.tags;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class TagEditorViewKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TagEditorModel f$0;
    public final /* synthetic */ TagEditorField f$1;

    public /* synthetic */ TagEditorViewKt$$ExternalSyntheticLambda1(TagEditorModel tagEditorModel, TagEditorField tagEditorField, int i) {
        this.$r8$classId = i;
        this.f$0 = tagEditorModel;
        this.f$1 = tagEditorField;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.values.put(this.f$1, it);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.values.put(this.f$1, it);
                break;
        }
        return Unit.INSTANCE;
    }
}
