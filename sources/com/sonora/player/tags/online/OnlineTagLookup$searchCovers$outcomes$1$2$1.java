package com.sonora.player.tags.online;

import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class OnlineTagLookup$searchCovers$outcomes$1$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $fallbackTerm;
    public final /* synthetic */ LookupSource $source;
    public final /* synthetic */ String $wantAlbum;
    public final /* synthetic */ String $wantArtist;
    public LookupSource L$0;
    public int label;

    /* renamed from: com.sonora.player.tags.online.OnlineTagLookup$searchCovers$outcomes$1$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function1 {
        public final /* synthetic */ String $fallbackTerm;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ LookupSource $source;
        public final /* synthetic */ String $wantAlbum;
        public final /* synthetic */ String $wantArtist;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(LookupSource lookupSource, String str, String str2, String str3, Continuation continuation, int i) {
            super(1, continuation);
            this.$r8$classId = i;
            this.$source = lookupSource;
            this.$wantArtist = str;
            this.$wantAlbum = str2;
            this.$fallbackTerm = str3;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    String str = this.$wantAlbum;
                    String str2 = this.$fallbackTerm;
                    return new AnonymousClass1(this.$source, this.$wantArtist, str, str2, (Continuation) obj, 0).invokeSuspend(Unit.INSTANCE);
                default:
                    String str3 = this.$wantAlbum;
                    String str4 = this.$fallbackTerm;
                    return new AnonymousClass1(this.$source, this.$wantArtist, str3, str4, (Continuation) obj, 1).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Serializable searchCovers;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                        OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
                        LookupSource lookupSource = LookupSource.musicbrainz;
                        LookupSource lookupSource2 = this.$source;
                        double d = lookupSource2 == lookupSource ? 14.0d : 10.0d;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(lookupSource2, this.$wantArtist, this.$wantAlbum, this.$fallbackTerm, null, 1);
                        this.label = 1;
                        obj = lookupHTTP.withDeadline(d, anonymousClass1, this);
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
                default:
                    int i2 = this.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        OnlineTagLookup onlineTagLookup2 = OnlineTagLookup.INSTANCE;
                        this.label = 1;
                        int ordinal = this.$source.ordinal();
                        String str = this.$wantAlbum;
                        String str2 = this.$wantArtist;
                        String str3 = this.$fallbackTerm;
                        if (ordinal == 0) {
                            searchCovers = DeezerLookup.INSTANCE$1.searchCovers(str2, str, str3, this);
                        } else if (ordinal == 1) {
                            searchCovers = DeezerLookup.INSTANCE.searchCovers(str2, str, str3, this);
                        } else {
                            if (ordinal != 2) {
                                throw new HttpException();
                            }
                            searchCovers = MusicBrainzLookup.INSTANCE.searchCovers(str2, str, this);
                        }
                        obj = searchCovers;
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineTagLookup$searchCovers$outcomes$1$2$1(LookupSource lookupSource, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.$source = lookupSource;
        this.$wantArtist = str;
        this.$wantAlbum = str2;
        this.$fallbackTerm = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnlineTagLookup$searchCovers$outcomes$1$2$1(this.$source, this.$wantArtist, this.$wantAlbum, this.$fallbackTerm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnlineTagLookup$searchCovers$outcomes$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m682access$attemptgIAlus;
        LookupSource lookupSource;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
            String str = this.$wantAlbum;
            LookupSource lookupSource2 = this.$source;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(lookupSource2, this.$wantArtist, str, this.$fallbackTerm, null, 0);
            this.L$0 = lookupSource2;
            this.label = 1;
            m682access$attemptgIAlus = OnlineTagLookup.m682access$attemptgIAlus(anonymousClass1, this);
            if (m682access$attemptgIAlus == coroutineSingletons) {
                return coroutineSingletons;
            }
            lookupSource = lookupSource2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lookupSource = this.L$0;
            ResultKt.throwOnFailure(obj);
            m682access$attemptgIAlus = ((Result) obj).value;
        }
        return new Pair(lookupSource, new Result(m682access$attemptgIAlus));
    }
}
