package com.sonora.player.tags.online;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class OnlineTagLookup$searchCovers$outcomes$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $fallbackTerm;
    public final /* synthetic */ ArrayList $sources;
    public final /* synthetic */ String $wantAlbum;
    public final /* synthetic */ String $wantArtist;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineTagLookup$searchCovers$outcomes$1(ArrayList arrayList, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.$sources = arrayList;
        this.$wantAlbum = str;
        this.$wantArtist = str2;
        this.$fallbackTerm = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OnlineTagLookup$searchCovers$outcomes$1 onlineTagLookup$searchCovers$outcomes$1 = new OnlineTagLookup$searchCovers$outcomes$1(this.$sources, this.$wantAlbum, this.$wantArtist, this.$fallbackTerm, continuation);
        onlineTagLookup$searchCovers$outcomes$1.L$0 = obj;
        return onlineTagLookup$searchCovers$outcomes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnlineTagLookup$searchCovers$outcomes$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.$sources.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                str = this.$wantAlbum;
                if (!hasNext) {
                    break;
                }
                Object next = it.next();
                if (((LookupSource) next) == LookupSource.musicbrainz) {
                    List list = LookupText.trailingBrackets;
                    if (!LookupText.isPlaceholder(str)) {
                    }
                }
                arrayList.add(next);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(JobKt.async$default(coroutineScope, null, new OnlineTagLookup$searchCovers$outcomes$1$2$1((LookupSource) it2.next(), this.$wantArtist, str, this.$fallbackTerm, null), 3));
            }
            this.label = 1;
            obj = JobKt.awaitAll(arrayList2, this);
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
