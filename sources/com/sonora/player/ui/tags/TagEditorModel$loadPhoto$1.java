package com.sonora.player.ui.tags;

import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.online.DeezerLookup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class TagEditorModel$loadPhoto$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Uri $uri;
    public byte[] L$0;
    public int label;
    public final /* synthetic */ TagEditorModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagEditorModel$loadPhoto$1(Context context, Uri uri, TagEditorModel tagEditorModel, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.this$0 = tagEditorModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorModel$loadPhoto$1(this.$context, this.$uri, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TagEditorModel$loadPhoto$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:8:0x0014, B:9:0x006a, B:12:0x0072, B:16:0x0085, B:19:0x0023, B:20:0x0051, B:22:0x0055, B:26:0x0027, B:27:0x0044, B:31:0x002e), top: B:2:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        byte[] bArr2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        AndroidImageBitmap androidImageBitmap = null;
        TagEditorModel tagEditorModel = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.$context;
                Uri uri = this.$uri;
                this.label = 1;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                obj = JobKt.withContext(DefaultIoScheduler.INSTANCE, new TagImages$readPicked$2(context, uri, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bArr2 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        androidImageBitmap = (AndroidImageBitmap) obj;
                        bArr = bArr2;
                        if (bArr != null || androidImageBitmap == null) {
                            tagEditorModel.setCoverMessage("That picture couldn't be loaded.");
                        } else {
                            tagEditorModel.getClass();
                            tagEditorModel.artwork$delegate.setValue(new ArtworkChange.Replace(bArr));
                            tagEditorModel.artworkPreview$delegate.setValue(androidImageBitmap);
                        }
                        tagEditorModel.isLoadingCover$delegate.setValue(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    bArr = (byte[]) obj;
                    if (bArr != null) {
                        this.L$0 = bArr;
                        this.label = 3;
                        Object withContext = JobKt.withContext(Dispatchers.Default, new TagImages$preview$2(bArr, null), this);
                        if (withContext == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        obj = withContext;
                        bArr2 = bArr;
                        androidImageBitmap = (AndroidImageBitmap) obj;
                        bArr = bArr2;
                    }
                    if (bArr != null) {
                    }
                    tagEditorModel.setCoverMessage("That picture couldn't be loaded.");
                    tagEditorModel.isLoadingCover$delegate.setValue(Boolean.FALSE);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            DeezerLookup deezerLookup = DeezerLookup.INSTANCE$1;
            this.label = 2;
            obj = DeezerLookup.normalizedJPEG$default(deezerLookup, (byte[]) obj, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            bArr = (byte[]) obj;
            if (bArr != null) {
            }
            if (bArr != null) {
            }
            tagEditorModel.setCoverMessage("That picture couldn't be loaded.");
            tagEditorModel.isLoadingCover$delegate.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            tagEditorModel.isLoadingCover$delegate.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
