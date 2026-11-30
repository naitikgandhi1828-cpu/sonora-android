package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import com.sonora.player.ui.tags.TagEditorModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class SheetsKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Function f$3;
    public final /* synthetic */ int f$4;

    public /* synthetic */ SheetsKt$$ExternalSyntheticLambda3(Object obj, Object obj2, Object obj3, Function function, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = function;
        this.f$4 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                Function2 function2 = (Function2) this.f$2;
                Function2 function22 = (Function2) this.f$3;
                Collections.SheetTitleBar((String) this.f$0, (Modifier) this.f$1, function2, function22, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Integer) obj2).getClass();
                DurationKt.MergedGroupRow((Track) this.f$0, (ArrayList) this.f$1, (Function1) this.f$2, (Function0) this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                Dimension.ActionButton((String) this.f$0, (String) this.f$2, (Modifier) this.f$1, (Function0) this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                List list = (List) this.f$2;
                Function0 function0 = (Function0) this.f$3;
                DialogsKt.ThemedConfirmationDialog((String) this.f$0, (String) this.f$1, list, function0, (ComposerImpl) obj, updateChangedFlags2);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                TagEditorModel tagEditorModel = (TagEditorModel) this.f$0;
                ContextScope contextScope = (ContextScope) this.f$2;
                Function0 function02 = (Function0) this.f$3;
                Collections.TagEditorForm(tagEditorModel, (List) this.f$1, contextScope, function02, (ComposerImpl) obj, updateChangedFlags3);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ SheetsKt$$ExternalSyntheticLambda3(String str, String str2, Modifier modifier, Function0 function0, int i) {
        this.$r8$classId = 2;
        this.f$0 = str;
        this.f$2 = str2;
        this.f$1 = modifier;
        this.f$3 = function0;
        this.f$4 = i;
    }
}
