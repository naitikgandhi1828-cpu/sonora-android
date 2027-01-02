package com.sonora.player.library;

import com.sonora.player.library.DuplicateFinder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$warmSongKeys$made$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ HashSet $missing;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$warmSongKeys$made$1(HashSet hashSet, Continuation continuation) {
        super(2, continuation);
        this.$missing = hashSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$warmSongKeys$made$1(this.$missing, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$warmSongKeys$made$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        HashSet hashSet = this.$missing;
        HashMap hashMap = new HashMap(hashSet.size() * 2);
        Iterator it = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            DuplicateFinder.RawTags rawTags = (DuplicateFinder.RawTags) next;
            hashMap.put(rawTags, DuplicateFinder.key(rawTags));
        }
        return hashMap;
    }
}
