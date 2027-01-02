package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MagnifierNode$onAttach$1 extends SuspendLambda implements Function2 {
    public int label;
    public final /* synthetic */ MagnifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagnifierNode$onAttach$1(MagnifierNode magnifierNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = magnifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MagnifierNode$onAttach$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((MagnifierNode$onAttach$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0049 -> B:6:0x004c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            androidx.compose.foundation.MagnifierNode r4 = r7.this$0
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L2e
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
        L21:
            kotlinx.coroutines.channels.BufferedChannel r8 = r4.drawSignalChannel
            if (r8 == 0) goto L2e
            r7.label = r3
            java.lang.Object r8 = r8.receive(r7)
            if (r8 != r0) goto L2e
            return r0
        L2e:
            androidx.compose.ui.draw.DrawResult r8 = r4.magnifier
            if (r8 == 0) goto L21
            androidx.compose.foundation.ImageKt$Image$1$1 r8 = androidx.compose.foundation.ImageKt$Image$1.AnonymousClass1.INSTANCE$2
            r7.label = r2
            kotlin.coroutines.CoroutineContext r1 = r7._context
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.runtime.MonotonicFrameClock r1 = androidx.compose.runtime.AnchoredGroupPath.getMonotonicFrameClock(r1)
            androidx.compose.runtime.snapshots.SnapshotKt$takeNewSnapshot$1 r5 = new androidx.compose.runtime.snapshots.SnapshotKt$takeNewSnapshot$1
            r6 = 2
            r5.<init>(r6, r8)
            java.lang.Object r8 = r1.withFrameNanos(r5, r7)
            if (r8 != r0) goto L4c
            return r0
        L4c:
            androidx.compose.ui.draw.DrawResult r8 = r4.magnifier
            if (r8 == 0) goto L21
            java.lang.Object r8 = r8.block
            android.widget.Magnifier r8 = (android.widget.Magnifier) r8
            r8.update()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MagnifierNode$onAttach$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
