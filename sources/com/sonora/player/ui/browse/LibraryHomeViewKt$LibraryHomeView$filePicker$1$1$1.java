package com.sonora.player.ui.browse;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.common.Toasts;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class LibraryHomeViewKt$LibraryHomeView$filePicker$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ MutableState $pickerMessage$delegate;
    public final /* synthetic */ List $uris;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryHomeViewKt$LibraryHomeView$filePicker$1$1$1(MediaLibrary mediaLibrary, List list, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$uris = list;
        this.$pickerMessage$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibraryHomeViewKt$LibraryHomeView$filePicker$1$1$1(this.$library, this.$uris, this.$pickerMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibraryHomeViewKt$LibraryHomeView$filePicker$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$library.importFiles(this.$uris, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MediaLibrary.ImportFilesResult importFilesResult = (MediaLibrary.ImportFilesResult) obj;
        String importFilesSummary = BrowseLogic.importFilesSummary(importFilesResult);
        if (importFilesResult.failed > 0) {
            this.$pickerMessage$delegate.setValue(new Pair("Add Files", importFilesSummary));
        } else {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
            Toasts.show(2500L, importFilesSummary, importFilesResult.added > 0 ? "checkmark.circle" : null);
        }
        return Unit.INSTANCE;
    }
}
