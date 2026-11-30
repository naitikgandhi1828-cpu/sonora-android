package com.sonora.player.ui.tags;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.ArtworkChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TagEditorModel f$0;

    public /* synthetic */ TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(TagEditorModel tagEditorModel, int i) {
        this.$r8$classId = i;
        this.f$0 = tagEditorModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TagEditorModel tagEditorModel = this.f$0;
                tagEditorModel.showAutoTag$delegate.setValue(Boolean.FALSE);
                break;
            case 1:
                TagEditorModel tagEditorModel2 = this.f$0;
                tagEditorModel2.showAutoTag$delegate.setValue(Boolean.TRUE);
                break;
            case 2:
                TagEditorModel tagEditorModel3 = this.f$0;
                tagEditorModel3.setCoverMessage(null);
                tagEditorModel3.showCoverPicker$delegate.setValue(Boolean.TRUE);
                break;
            case 3:
                ArtworkChange.Remove remove = ArtworkChange.Remove.INSTANCE;
                TagEditorModel tagEditorModel4 = this.f$0;
                tagEditorModel4.artwork$delegate.setValue(remove);
                tagEditorModel4.artworkPreview$delegate.setValue(null);
                tagEditorModel4.setCoverMessage(null);
                break;
            case 4:
                ArtworkChange.Keep keep = ArtworkChange.Keep.INSTANCE;
                TagEditorModel tagEditorModel5 = this.f$0;
                tagEditorModel5.artwork$delegate.setValue(keep);
                tagEditorModel5.artworkPreview$delegate.setValue(null);
                tagEditorModel5.setCoverMessage(null);
                break;
            case OffsetKt.Right /* 5 */:
                TagEditorModel tagEditorModel6 = this.f$0;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = tagEditorModel6.previousLyrics$delegate;
                String str = (String) parcelableSnapshotMutableState.getValue();
                if (str != null) {
                    tagEditorModel6.values.put(TagEditorField.lyrics, str);
                    parcelableSnapshotMutableState.setValue(null);
                    tagEditorModel6.setLyricsMessage(null);
                }
                break;
            case OffsetKt.End /* 6 */:
                TagEditorModel tagEditorModel7 = this.f$0;
                tagEditorModel7.showCoverPicker$delegate.setValue(Boolean.FALSE);
                break;
            case 7:
                this.f$0.validationMessage$delegate.setValue(null);
                break;
            default:
                this.f$0.summaryMessage$delegate.setValue(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
