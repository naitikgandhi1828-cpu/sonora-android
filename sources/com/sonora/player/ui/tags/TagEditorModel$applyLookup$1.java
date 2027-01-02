package com.sonora.player.ui.tags;

import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.sonora.player.tags.ArtworkChange;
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
public final class TagEditorModel$applyLookup$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte[] $cover;
    public int label;
    public final /* synthetic */ TagEditorModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagEditorModel$applyLookup$1(byte[] bArr, TagEditorModel tagEditorModel, Continuation continuation) {
        super(2, continuation);
        this.$cover = bArr;
        this.this$0 = tagEditorModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorModel$applyLookup$1(this.$cover, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TagEditorModel$applyLookup$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        byte[] bArr = this.$cover;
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
        Unit unit = Unit.INSTANCE;
        if (androidImageBitmap == null) {
            return unit;
        }
        TagEditorModel tagEditorModel = this.this$0;
        tagEditorModel.artwork$delegate.setValue(new ArtworkChange.Replace(bArr));
        tagEditorModel.artworkPreview$delegate.setValue(androidImageBitmap);
        tagEditorModel.setCoverMessage(null);
        return unit;
    }
}
