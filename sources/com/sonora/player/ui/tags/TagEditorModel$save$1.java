package com.sonora.player.ui.tags;

import coil.size.Dimension;
import com.sonora.player.App;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$applyTagEdit$2;
import com.sonora.player.library.TagEditResult;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.TagSet;
import com.sonora.player.ui.common.Haptics;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class TagEditorModel$save$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArtworkChange $change;
    public final /* synthetic */ List $ids;
    public final /* synthetic */ TagSet $tags;
    public final /* synthetic */ boolean $write;
    public int label;
    public final /* synthetic */ TagEditorModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagEditorModel$save$1(List list, TagSet tagSet, ArtworkChange artworkChange, boolean z, TagEditorModel tagEditorModel, Continuation continuation) {
        super(2, continuation);
        this.$ids = list;
        this.$tags = tagSet;
        this.$change = artworkChange;
        this.$write = z;
        this.this$0 = tagEditorModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TagEditorModel$save$1(this.$ids, this.$tags, this.$change, this.$write, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TagEditorModel$save$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TagEditResult result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaLibrary library = App.getLibrary();
                List list = this.$ids;
                TagSet tagSet = this.$tags;
                ArtworkChange artworkChange = this.$change;
                boolean z = this.$write;
                this.label = 1;
                obj = JobKt.withContext(library.env.main, new MediaLibrary$applyTagEdit$2(library, list, tagSet, artworkChange, z, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            result = (TagEditResult) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "The save didn't finish.";
            }
            result = new TagEditResult(0, 0, Dimension.listOf(new Pair("Tags", message)));
        }
        TagEditorModel tagEditorModel = this.this$0;
        tagEditorModel.isSaving$delegate.setValue(Boolean.FALSE);
        Regex regex = TagEditorLogic.plainInteger;
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        int i2 = result.written;
        if (i2 > 0) {
            arrayList.add("Saved into " + (i2 == 1 ? "1 file" : ErrorCode$EnumUnboxingLocalUtility.m(" files", i2)) + ".");
        }
        int i3 = result.libraryOnly;
        if (i3 > 0) {
            arrayList.add("Saved in Sonora only for " + (i3 == 1 ? "1 song" : ErrorCode$EnumUnboxingLocalUtility.m(" songs", i3)) + ".");
        }
        List list2 = result.failures;
        if (!list2.isEmpty()) {
            arrayList.add("");
            int size = list2.size();
            arrayList.add("Couldn't update " + (size != 1 ? ErrorCode$EnumUnboxingLocalUtility.m(" files", size) : "1 file") + ":");
            for (Pair pair : CollectionsKt.take(list2, 5)) {
                arrayList.add("• " + pair.first + ": " + pair.second);
            }
            if (list2.size() > 5) {
                arrayList.add("…and " + (list2.size() - 5) + " more.");
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add("Nothing needed changing.");
        }
        String str = list2.isEmpty() ? "Tags Saved" : (i2 > 0 || i3 > 0) ? "Saved with Problems" : "Couldn't Save Into Files";
        String joinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, null, 62);
        if (list2.isEmpty()) {
            Haptics.success();
        }
        tagEditorModel.summaryTitle$delegate.setValue(str);
        tagEditorModel.summaryMessage$delegate.setValue(joinToString$default);
        return Unit.INSTANCE;
    }
}
