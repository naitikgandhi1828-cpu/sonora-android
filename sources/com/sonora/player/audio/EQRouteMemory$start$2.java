package com.sonora.player.audio;

import androidx.compose.runtime.AnchoredGroupPath;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.audio.EQRouteMemory$start$4;
import com.sonora.player.settings.AppSettings;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class EQRouteMemory$start$2 extends SuspendLambda implements Function2 {
    public int label;

    /* renamed from: com.sonora.player.audio.EQRouteMemory$start$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            EQRouteBook eQRouteBook;
            OutputRoute outputRoute = (OutputRoute) obj;
            AppSettings appSettings = EQRouteMemory.settings;
            if (appSettings != null && (eQRouteBook = EQRouteMemory.book) != null && outputRoute != null) {
                EQRouteMemory.currentRouteLabel$delegate.setValue(outputRoute.label);
                boolean eqPerDevice = appSettings.getEqPerDevice();
                EQRouteSnapshot snapshotOf = EQRouteMemory.snapshotOf(appSettings);
                String str = outputRoute.key;
                EQRouteSnapshot eQRouteSnapshot = null;
                if (str != null && !str.equals(eQRouteBook.currentKey)) {
                    String str2 = eQRouteBook.currentKey;
                    if (eqPerDevice && str2.length() > 0) {
                        eQRouteBook.store(snapshotOf, str2);
                    }
                    eQRouteBook.currentKey = str;
                    if (eqPerDevice) {
                        EQRouteSnapshot eQRouteSnapshot2 = (EQRouteSnapshot) ((LinkedHashMap) eQRouteBook.snapshots).get(str);
                        if (eQRouteSnapshot2 != null) {
                            eQRouteSnapshot = eQRouteSnapshot2;
                        } else {
                            eQRouteBook.store(snapshotOf, str);
                        }
                    }
                }
                if (eQRouteSnapshot != null) {
                    EQRouteMemory.apply(eQRouteSnapshot);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EQRouteMemory$start$2(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EQRouteMemory$start$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new App$$ExternalSyntheticLambda3(4));
            AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
            this.label = 1;
            Object collect = snapshotFlow.collect(new EQRouteMemory$start$4.AnonymousClass2(new Ref$IntRef(), 7, anonymousClass2), this);
            if (collect != coroutineSingletons) {
                collect = unit;
            }
            if (collect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
