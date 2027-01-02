package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$importDocumentsFolder$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class LibraryHomeViewKt$LibraryHomeView$1$1$1$5$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $importMessage$delegate;
    public final /* synthetic */ MediaLibrary $library;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryHomeViewKt$LibraryHomeView$1$1$1$5$1$1(MediaLibrary mediaLibrary, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$importMessage$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibraryHomeViewKt$LibraryHomeView$1$1$1$5$1$1(this.$library, this.$importMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibraryHomeViewKt$LibraryHomeView$1$1$1$5$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            MediaLibrary mediaLibrary = this.$library;
            obj = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$importDocumentsFolder$2(mediaLibrary, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MediaLibrary.SonoraFolderResult result = (MediaLibrary.SonoraFolderResult) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.reachable) {
            int i2 = result.added;
            if (i2 > 0) {
                str = "Added " + i2 + " song" + (i2 == 1 ? "" : "s") + " from the Sonora folder.";
            } else {
                int i3 = result.total;
                if (i3 == 0) {
                    str = "The Sonora folder has no music in it yet. In the file manager, open Music › Sonora, copy your songs or folders of songs there, then tap this again.";
                } else {
                    int i4 = result.removed;
                    if (i4 > 0) {
                        String str2 = i4 == 1 ? "" : "s";
                        String str3 = i4 == 1 ? "was" : "were";
                        StringBuilder sb = new StringBuilder("Nothing new. ");
                        sb.append(i4);
                        sb.append(" song");
                        sb.append(str2);
                        sb.append(" no longer in the folder ");
                        str = Scale$$ExternalSyntheticOutline0.m(sb, str3, " taken out of the library.");
                    } else {
                        str = "Nothing new. All " + i3 + " song" + (i3 == 1 ? "" : "s") + " in the Sonora folder are already in your library.";
                    }
                }
            }
        } else {
            str = "Sonora could not open its folder (Music › Sonora). Check that the phone's storage is available and that Sonora has “All files access”, then tap this again.";
        }
        this.$importMessage$delegate.setValue(str);
        return Unit.INSTANCE;
    }
}
