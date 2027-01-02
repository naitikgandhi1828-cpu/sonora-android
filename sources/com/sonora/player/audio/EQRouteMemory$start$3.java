package com.sonora.player.audio;

import androidx.compose.runtime.AnchoredGroupPath;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda21;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class EQRouteMemory$start$3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ EQRouteBook $book;
    public final /* synthetic */ AppSettings $settings;
    public int label;

    /* renamed from: com.sonora.player.audio.EQRouteMemory$start$3$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ EQRouteBook $book;
        public final /* synthetic */ AppSettings $settings;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EQRouteBook eQRouteBook, AppSettings appSettings, Continuation continuation) {
            super(2, continuation);
            this.$book = eQRouteBook;
            this.$settings = appSettings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$book, this.$settings, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((EQRouteSnapshot) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (JobKt.delay(500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AppSettings appSettings = this.$settings;
            boolean eqPerDevice = appSettings.getEqPerDevice();
            boolean z = EQRouteMemory.isApplying;
            EQRouteSnapshot snapshotOf = EQRouteMemory.snapshotOf(appSettings);
            EQRouteBook eQRouteBook = this.$book;
            if (!z && eqPerDevice && eQRouteBook.currentKey.length() != 0) {
                eQRouteBook.store(snapshotOf, eQRouteBook.currentKey);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EQRouteMemory$start$3(EQRouteBook eQRouteBook, AppSettings appSettings, Continuation continuation) {
        super(2, continuation);
        this.$settings = appSettings;
        this.$book = eQRouteBook;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EQRouteMemory$start$3(this.$book, this.$settings, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EQRouteMemory$start$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppSettings appSettings = this.$settings;
            ConnectionPool connectionPool = new ConnectionPool(9, AnchoredGroupPath.snapshotFlow(new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 1)));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$book, appSettings, null);
            this.label = 1;
            if (FlowKt.collectLatest(connectionPool, anonymousClass2, this) == coroutineSingletons) {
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
