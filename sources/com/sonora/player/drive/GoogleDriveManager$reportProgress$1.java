package com.sonora.player.drive;

import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class GoogleDriveManager$reportProgress$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ long $bytes;
    public final /* synthetic */ String $fileID;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$reportProgress$1(GoogleDriveManager googleDriveManager, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = googleDriveManager;
        this.$fileID = str;
        this.$bytes = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveManager$reportProgress$1(this.this$0, this.$fileID, this.$bytes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GoogleDriveManager$reportProgress$1 googleDriveManager$reportProgress$1 = (GoogleDriveManager$reportProgress$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        googleDriveManager$reportProgress$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        GoogleDriveManager googleDriveManager = this.this$0;
        Map activeBytes = googleDriveManager.getActiveBytes();
        String str = this.$fileID;
        Long l = (Long) activeBytes.get(str);
        if (l != null) {
            long longValue = l.longValue();
            long j = this.$bytes;
            if (j > longValue) {
                googleDriveManager.setActiveBytes(MapsKt__MapsKt.plus(googleDriveManager.getActiveBytes(), new Pair(str, Long.valueOf(j))));
                googleDriveManager.platform.keepAwake();
            }
        }
        return Unit.INSTANCE;
    }
}
