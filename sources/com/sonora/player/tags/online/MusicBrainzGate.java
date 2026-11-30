package com.sonora.player.tags.online;

import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class MusicBrainzGate {
    public static final MusicBrainzGate shared = new MusicBrainzGate();
    public long nextSlot;
    public final Function0 now;
    public final Function2 sleep;
    public final long spacing;

    /* renamed from: com.sonora.player.tags.online.MusicBrainzGate$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public /* synthetic */ long J$0;
        public int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.J$0 = ((Number) obj).longValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.J$0;
                this.label = 1;
                if (JobKt.delay(j, this) == coroutineSingletons) {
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

    public MusicBrainzGate() {
        App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = new App$$ExternalSyntheticLambda3(19);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
        this.now = app$$ExternalSyntheticLambda3;
        this.sleep = anonymousClass2;
        this.nextSlot = Long.MIN_VALUE;
        this.spacing = 1100L;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object waitTurn(ContinuationImpl continuationImpl) {
        MusicBrainzGate$waitTurn$1 musicBrainzGate$waitTurn$1;
        int i;
        long j;
        if (continuationImpl instanceof MusicBrainzGate$waitTurn$1) {
            musicBrainzGate$waitTurn$1 = (MusicBrainzGate$waitTurn$1) continuationImpl;
            int i2 = musicBrainzGate$waitTurn$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                musicBrainzGate$waitTurn$1.label = i2 - Integer.MIN_VALUE;
                Object obj = musicBrainzGate$waitTurn$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = musicBrainzGate$waitTurn$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    synchronized (this) {
                        long longValue = ((Number) this.now.invoke()).longValue();
                        long max = Math.max(longValue, this.nextSlot);
                        this.nextSlot = this.spacing + max;
                        j = max - longValue;
                    }
                    if (j > 0) {
                        Function2 function2 = this.sleep;
                        Long l = new Long(j);
                        musicBrainzGate$waitTurn$1.label = 1;
                        if (function2.invoke(l, musicBrainzGate$waitTurn$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CoroutineContext coroutineContext = musicBrainzGate$waitTurn$1._context;
                Intrinsics.checkNotNull(coroutineContext);
                JobKt.ensureActive(coroutineContext);
                return Unit.INSTANCE;
            }
        }
        musicBrainzGate$waitTurn$1 = new MusicBrainzGate$waitTurn$1(this, continuationImpl);
        Object obj2 = musicBrainzGate$waitTurn$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = musicBrainzGate$waitTurn$1.label;
        if (i != 0) {
        }
        CoroutineContext coroutineContext2 = musicBrainzGate$waitTurn$1._context;
        Intrinsics.checkNotNull(coroutineContext2);
        JobKt.ensureActive(coroutineContext2);
        return Unit.INSTANCE;
    }
}
