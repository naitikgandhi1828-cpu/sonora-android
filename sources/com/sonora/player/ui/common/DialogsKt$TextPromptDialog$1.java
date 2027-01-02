package com.sonora.player.ui.common;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.tags.TagEditorField;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class DialogsKt$TextPromptDialog$1 implements Function2 {
    public final /* synthetic */ boolean $canConfirm;
    public final /* synthetic */ Object $confirm;
    public final /* synthetic */ Object $confirmLabel;
    public final /* synthetic */ int $r8$classId = 1;

    public DialogsKt$TextPromptDialog$1(TagEditorModel tagEditorModel, boolean z, ContextScope contextScope) {
        this.$confirmLabel = tagEditorModel;
        this.$canConfirm = z;
        this.$confirm = contextScope;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A((String) this.$confirmLabel, (Function0) this.$confirm, null, true, this.$canConfirm, 0L, composerImpl, 3072, 36);
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TagEditorField tagEditorField = TagEditorField.lyrics;
                    TagEditorModel tagEditorModel = (TagEditorModel) this.$confirmLabel;
                    String value = tagEditorModel.value(tagEditorField);
                    composerImpl2.startReplaceGroup(784387009);
                    boolean changedInstance = composerImpl2.changedInstance(tagEditorModel);
                    Object rememberedValue = composerImpl2.rememberedValue();
                    Object obj3 = Composer$Companion.Empty;
                    if (changedInstance || rememberedValue == obj3) {
                        rememberedValue = new TagEditorViewKt$TagEditorForm$1$1$7$$ExternalSyntheticLambda0(tagEditorModel, 2);
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    composerImpl2.end(false);
                    ListsKt.m694TextFieldRowalLd7nY(null, value, function1, null, ((Set) tagEditorModel.mixed$delegate.getValue()).contains(tagEditorField) ? "Multiple values — leave empty to keep" : "Paste or type lyrics", 0.0f, false, 8, 8, !tagEditorModel.isSaving(), 0, 0, false, 0, null, composerImpl2, 114819078, 0, 31784);
                    if (!this.$canConfirm) {
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = tagEditorModel.isFindingLyrics$delegate;
                        boolean z = !((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
                        boolean booleanValue = ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
                        composerImpl2.startReplaceGroup(784403446);
                        boolean changedInstance2 = composerImpl2.changedInstance(tagEditorModel);
                        Object obj4 = (ContextScope) this.$confirm;
                        boolean changedInstance3 = changedInstance2 | composerImpl2.changedInstance(obj4);
                        Object rememberedValue2 = composerImpl2.rememberedValue();
                        if (changedInstance3 || rememberedValue2 == obj3) {
                            rememberedValue2 = new ScrollerKt$$ExternalSyntheticLambda0(tagEditorModel, 8, obj4);
                            composerImpl2.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl2.end(false);
                        ListsKt.ButtonRow("Find Lyrics Online", null, "text.magnifyingglass", null, z, booleanValue, null, (Function0) rememberedValue2, composerImpl2, 390, 74);
                        if (((String) tagEditorModel.previousLyrics$delegate.getValue()) != null) {
                            composerImpl2.startReplaceGroup(784409322);
                            boolean changedInstance4 = composerImpl2.changedInstance(tagEditorModel);
                            Object rememberedValue3 = composerImpl2.rememberedValue();
                            if (changedInstance4 || rememberedValue3 == obj3) {
                                rememberedValue3 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 5);
                                composerImpl2.updateRememberedValue(rememberedValue3);
                            }
                            composerImpl2.end(false);
                            ListsKt.ButtonRow("Restore Previous Lyrics", null, "arrow.uturn.backward", null, false, false, null, (Function0) rememberedValue3, composerImpl2, 390, 122);
                        }
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public DialogsKt$TextPromptDialog$1(String str, Function0 function0, boolean z) {
        this.$confirmLabel = str;
        this.$confirm = function0;
        this.$canConfirm = z;
    }
}
