package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import com.sonora.player.library.MediaLibrary;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class SearchViewKt$SearchView$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $found$delegate;
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ MutableState $query$delegate;
    public int label;

    /* renamed from: com.sonora.player.ui.browse.SearchViewKt$SearchView$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ MutableState $found$delegate;
        public /* synthetic */ Object L$0;
        public int label;

        /* renamed from: com.sonora.player.ui.browse.SearchViewKt$SearchView$1$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Pair $groups;
            public final /* synthetic */ String $text;
            public final /* synthetic */ List $tracks;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, List list, Pair pair, Continuation continuation) {
                super(2, continuation);
                this.$text = str;
                this.$tracks = list;
                this.$groups = pair;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$text, this.$tracks, this.$groups, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                Pair pair = this.$groups;
                return BrowseLogic.search(this.$text, this.$tracks, (List) pair.first, (List) pair.second);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$found$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$found$delegate, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableState mutableState;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Triple triple = (Triple) this.L$0;
                String str = (String) triple.first;
                List list = (List) triple.second;
                Pair pair = (Pair) triple.third;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(str, list, pair, null);
                MutableState mutableState2 = this.$found$delegate;
                this.L$0 = mutableState2;
                this.label = 1;
                Object withContext = JobKt.withContext(defaultScheduler, anonymousClass1, this);
                if (withContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = withContext;
                mutableState = mutableState2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableState.setValue((SearchResults) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchViewKt$SearchView$1$1(MediaLibrary mediaLibrary, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$query$delegate = mutableState;
        this.$found$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SearchViewKt$SearchView$1$1(this.$library, this.$query$delegate, this.$found$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchViewKt$SearchView$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new BrowseViewsKt$$ExternalSyntheticLambda28(this.$library, this.$query$delegate, 3));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$found$delegate, null);
            this.label = 1;
            if (FlowKt.collectLatest(snapshotFlow, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
