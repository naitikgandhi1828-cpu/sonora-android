package com.sonora.player.ui.tags;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.SonoraThemeKt;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class TagEditorViewKt$TagEditorView$1 implements Function2 {
    public final /* synthetic */ TagEditorModel $model;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TagEditorViewKt$TagEditorView$1(TagEditorModel tagEditorModel, int i) {
        this.$r8$classId = i;
        this.$model = tagEditorModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", (Function0) composerImpl.consume(SonoraThemeKt.LocalDismiss), null, false, !this.$model.isSaving(), 0L, composerImpl, 6, 44);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(784331767);
                    TagEditorModel tagEditorModel = this.$model;
                    if (tagEditorModel.getShowsPerSongFields()) {
                        Collections.m663TextRowp667fCs(this.$model, TagEditorField.title, 0, composerImpl2, 48, 4);
                    }
                    composerImpl2.end(false);
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.artist, 0, composerImpl2, 48, 4);
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.composer, 0, composerImpl2, 48, 4);
                    Collections.TrackNumberRow(tagEditorModel, composerImpl2, 0);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.album, 0, composerImpl3, 48, 4);
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.albumArtist, 0, composerImpl3, 48, 4);
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.genre, 0, composerImpl3, 48, 4);
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.year, 0, composerImpl3, 48, 4);
                    Collections.m663TextRowp667fCs(this.$model, TagEditorField.discNumber, 7, composerImpl3, 432, 0);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TagEditorField tagEditorField = TagEditorField.comment;
                    TagEditorModel tagEditorModel2 = this.$model;
                    String value = tagEditorModel2.value(tagEditorField);
                    composerImpl4.startReplaceGroup(784358690);
                    boolean changedInstance = composerImpl4.changedInstance(tagEditorModel2);
                    Object rememberedValue = composerImpl4.rememberedValue();
                    if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0(tagEditorModel2, 0);
                        composerImpl4.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    composerImpl4.end(false);
                    ListsKt.m694TextFieldRowalLd7nY(null, value, function1, null, ((Set) tagEditorModel2.mixed$delegate.getValue()).contains(tagEditorField) ? "Multiple values — leave empty to keep" : "Comment", 0.0f, false, 1, 4, !tagEditorModel2.isSaving(), 0, 0, false, 0, null, composerImpl4, 114819078, 0, 31784);
                }
                break;
            default:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    TagEditorModel tagEditorModel3 = this.$model;
                    boolean booleanValue = ((Boolean) tagEditorModel3.editPerSongFields$delegate.getValue()).booleanValue();
                    composerImpl5.startReplaceGroup(784425973);
                    boolean changedInstance2 = composerImpl5.changedInstance(tagEditorModel3);
                    Object rememberedValue2 = composerImpl5.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0(tagEditorModel3, 3);
                        composerImpl5.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl5.end(false);
                    ListsKt.ToggleRow("Edit title, track number & lyrics", booleanValue, (Function1) rememberedValue2, null, null, null, false, composerImpl5, 6, 120);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
