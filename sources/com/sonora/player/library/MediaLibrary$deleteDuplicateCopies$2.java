package com.sonora.player.library;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class MediaLibrary$deleteDuplicateCopies$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $fromDrive;
    public final /* synthetic */ List $keepers;
    public final /* synthetic */ Function2 $progress;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$deleteDuplicateCopies$2(MediaLibrary mediaLibrary, List list, Continuation continuation, Function2 function2, boolean z) {
        super(2, continuation);
        this.$keepers = list;
        this.this$0 = mediaLibrary;
        this.$fromDrive = z;
        this.$progress = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        boolean z = this.$fromDrive;
        Function2 function2 = this.$progress;
        return new MediaLibrary$deleteDuplicateCopies$2(this.this$0, this.$keepers, continuation, function2, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$deleteDuplicateCopies$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = this.$keepers;
            HashSet hashSet = list != null ? CollectionsKt.toHashSet(list) : null;
            MediaLibrary mediaLibrary = this.this$0;
            List mergedGroups = mediaLibrary.getMergedGroups();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : mergedGroups) {
                MergedSongGroup mergedSongGroup = (MergedSongGroup) obj2;
                if (hashSet == null || hashSet.contains(mergedSongGroup.keeper)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((MergedSongGroup) it.next()).copies);
            }
            this.label = 1;
            obj = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$deleteFiles$2(mediaLibrary, arrayList2, null, this.$progress, this.$fromDrive), this);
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
