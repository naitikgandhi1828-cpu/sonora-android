package com.sonora.player.library;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$refreshAddedDatesOnce$dates$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $jobs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$refreshAddedDatesOnce$dates$1(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.$jobs = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$refreshAddedDatesOnce$dates$1(this.$jobs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$refreshAddedDatesOnce$dates$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long added;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.$jobs;
        HashMap hashMap = new HashMap(arrayList.size() * 2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.first;
            File file = (File) pair.second;
            if (file.isFile() && (added = CloseableKt.added(file, System.currentTimeMillis())) != null) {
                hashMap.put(str, new Long(added.longValue()));
            }
        }
        return hashMap;
    }
}
