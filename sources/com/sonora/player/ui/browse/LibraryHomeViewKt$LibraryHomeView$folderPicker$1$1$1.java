package com.sonora.player.ui.browse;

import androidx.compose.runtime.MutableState;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$addRoot$2;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class LibraryHomeViewKt$LibraryHomeView$folderPicker$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ String $path;
    public final /* synthetic */ MutableState $pickerMessage$delegate;
    public int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryHomeViewKt$LibraryHomeView$folderPicker$1$1$1(MediaLibrary mediaLibrary, String str, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$path = str;
        this.$pickerMessage$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibraryHomeViewKt$LibraryHomeView$folderPicker$1$1$1(this.$library, this.$path, this.$pickerMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibraryHomeViewKt$LibraryHomeView$folderPicker$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        MediaLibrary mediaLibrary = this.$library;
        Unit unit = Unit.INSTANCE;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int size = mediaLibrary.getRoots().size();
            this.I$0 = size;
            this.label = 1;
            Object withContext = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$addRoot$2(mediaLibrary, this.$path, null), this);
            if (withContext != coroutineSingletons) {
                withContext = unit;
            }
            if (withContext == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = size;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
        }
        if (mediaLibrary.getRoots().size() == i) {
            String str = (String) mediaLibrary.scanStatus$delegate.getValue();
            if (str.length() == 0) {
                str = "That folder could not be added.";
            }
            this.$pickerMessage$delegate.setValue(new Pair("Add Folder", str));
        }
        return unit;
    }
}
