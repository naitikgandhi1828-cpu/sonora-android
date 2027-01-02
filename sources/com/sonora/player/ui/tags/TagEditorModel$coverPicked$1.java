package com.sonora.player.ui.tags;

import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.online.TagLookupError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class TagEditorModel$coverPicked$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte[] $data;
    public int label;
    public final /* synthetic */ TagEditorModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagEditorModel$coverPicked$1(byte[] bArr, TagEditorModel tagEditorModel, Continuation continuation) {
        super(2, continuation);
        this.$data = bArr;
        this.this$0 = tagEditorModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorModel$coverPicked$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TagEditorModel$coverPicked$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        byte[] bArr = this.$data;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = JobKt.withContext(Dispatchers.Default, new TagImages$preview$2(bArr, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) obj;
        TagEditorModel tagEditorModel = this.this$0;
        if (androidImageBitmap != null) {
            tagEditorModel.artwork$delegate.setValue(new ArtworkChange.Replace(bArr));
            tagEditorModel.artworkPreview$delegate.setValue(androidImageBitmap);
            tagEditorModel.setCoverMessage("Cover chosen. Tap Save to keep it.");
        } else {
            tagEditorModel.setCoverMessage(new TagLookupError(TagLookupError.Kind.badImage).kind.errorDescription);
        }
        return Unit.INSTANCE;
    }
}
