package com.sonora.player.ui.tags;

import androidx.emoji2.text.MetadataRepo;
import com.sonora.player.tags.online.LRCLibLookup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class TagEditorModel$findLyricsOnline$1$found$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MetadataRepo $query;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagEditorModel$findLyricsOnline$1$found$1(MetadataRepo metadataRepo, Continuation continuation) {
        super(2, continuation);
        this.$query = metadataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorModel$findLyricsOnline$1$found$1(this.$query, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TagEditorModel$findLyricsOnline$1$found$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LRCLibLookup lRCLibLookup = LRCLibLookup.INSTANCE;
            MetadataRepo metadataRepo = this.$query;
            this.label = 1;
            obj = lRCLibLookup.find((String) metadataRepo.mMetadataList, (String) metadataRepo.mEmojiCharArray, (String) metadataRepo.mRootNode, (Double) metadataRepo.mTypeface, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
