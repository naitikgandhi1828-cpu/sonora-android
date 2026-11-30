package com.sonora.player.library;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$deleteFiles$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $fromDrive;
    public final /* synthetic */ List $ids;
    public final /* synthetic */ Function2 $progress;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$deleteFiles$2(MediaLibrary mediaLibrary, List list, Continuation continuation, Function2 function2, boolean z) {
        super(2, continuation);
        this.$ids = list;
        this.this$0 = mediaLibrary;
        this.$fromDrive = z;
        this.$progress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        boolean z = this.$fromDrive;
        Function2 function2 = this.$progress;
        return new MediaLibrary$deleteFiles$2(this.this$0, this.$ids, continuation, function2, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$deleteFiles$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaLibrary mediaLibrary;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.$ids.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                mediaLibrary = this.this$0;
                if (!hasNext) {
                    break;
                }
                Track track = mediaLibrary.track((String) it.next());
                if (track == null || !hashSet.add(track.id)) {
                    track = null;
                }
                if (track != null) {
                    arrayList.add(track);
                }
            }
            this.label = 1;
            ExecutorService executorService = MediaLibrary.saveQueue;
            obj = mediaLibrary.deleteTracksNow(arrayList, this.$fromDrive, this.$progress, this);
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
