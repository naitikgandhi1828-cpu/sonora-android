package com.sonora.player.ui.browse;

import coil.util.Lifecycles;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda4;
import com.sonora.player.library.SongDeleteReport;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.Toasts;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class FileDeletion$start$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $title;
    public final /* synthetic */ boolean $toastWhenClean;
    public final /* synthetic */ SuspendLambda $work;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FileDeletion$start$1(Function2 function2, boolean z, String str, Continuation continuation) {
        super(2, continuation);
        this.$work = (SuspendLambda) function2;
        this.$toastWhenClean = z;
        this.$title = str;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileDeletion$start$1(this.$work, this.$toastWhenClean, this.$title, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileDeletion$start$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        String str = this.$title;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r13 = this.$work;
                DriveAPI$$ExternalSyntheticLambda4 driveAPI$$ExternalSyntheticLambda4 = new DriveAPI$$ExternalSyntheticLambda4(1, str);
                this.label = 1;
                obj = r13.invoke(driveAPI$$ExternalSyntheticLambda4, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SongDeleteReport songDeleteReport = (SongDeleteReport) obj;
            FileDeletion.running$delegate.setValue(null);
            if (songDeleteReport.problems.isEmpty()) {
                Haptics.success();
            }
            ArrayList arrayList = new ArrayList();
            int i2 = songDeleteReport.deleted;
            String str2 = "Deleted " + i2 + " file" + (i2 == 1 ? "" : "s");
            long j = songDeleteReport.freedBytes;
            if (j > 0) {
                str2 = str2 + " · " + Lifecycles.getByteSize(j) + " freed";
            }
            int i3 = songDeleteReport.movedToDriveBin;
            if (i3 > 0) {
                str2 = str2 + " · " + i3 + " moved to the Bin in Google Drive";
            }
            arrayList.add(str2 + ".");
            List list = songDeleteReport.problems;
            if (!list.isEmpty()) {
                arrayList.add(list.size() + " problem" + (list.size() == 1 ? "" : "s") + ":");
                arrayList.add(CollectionsKt.joinToString$default(CollectionsKt.take(list, 20), "\n\n", null, null, null, 62));
                if (list.size() > 20) {
                    arrayList.add("…and " + (list.size() - 20) + " more.");
                }
            }
            String joinToString$default = CollectionsKt.joinToString$default(arrayList, "\n\n", null, null, null, 62);
            if (this.$toastWhenClean && list.isEmpty()) {
                Toasts.show(2500L, joinToString$default, "trash");
            } else {
                FileDeletion.result$delegate.setValue(new Pair(str, joinToString$default));
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            FileDeletion.running$delegate.setValue(null);
            throw th;
        }
    }
}
