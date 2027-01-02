package com.sonora.player.ui.browse;

import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class PlayerTransition$interceptWhileClosing$2 extends RestrictedSuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PlayerTransition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerTransition$interceptWhileClosing$2(PlayerTransition playerTransition, Continuation continuation) {
        super(2, continuation);
        this.this$0 = playerTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PlayerTransition$interceptWhileClosing$2 playerTransition$interceptWhileClosing$2 = new PlayerTransition$interceptWhileClosing$2(this.this$0, continuation);
        playerTransition$interceptWhileClosing$2.L$0 = obj;
        return playerTransition$interceptWhileClosing$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((PlayerTransition$interceptWhileClosing$2) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r9.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L2e
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L19:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r10 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r10
            r1 = r10
        L21:
            androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r9.L$0 = r1
            r9.label = r2
            java.lang.Object r10 = r1.awaitPointerEvent(r10, r9)
            if (r10 != r0) goto L2e
            return r0
        L2e:
            androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
            com.sonora.player.ui.browse.PlayerTransition r3 = r9.this$0
            boolean r4 = r3.isShown()
            if (r4 != 0) goto L21
            java.lang.Object r4 = r10.changes
            int r5 = r4.size()
            r6 = 0
            r7 = r6
        L40:
            if (r7 >= r5) goto L4e
            java.lang.Object r8 = r4.get(r7)
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            r8.consume()
            int r7 = r7 + 1
            goto L40
        L4e:
            int r10 = r10.type
            r5 = 2
            boolean r10 = androidx.compose.ui.input.pointer.PointerType.m407equalsimpl0(r10, r5)
            if (r10 == 0) goto L21
            boolean r10 = r4.isEmpty()
            if (r10 != 0) goto L21
            java.lang.Object r10 = r4.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            long r4 = r10.position
            androidx.compose.ui.layout.LayoutCoordinates r10 = r3.overlayCoords
            if (r10 != 0) goto L6a
            goto L9f
        L6a:
            androidx.compose.ui.layout.LayoutCoordinates r7 = r3.miniBarCoords
            if (r7 != 0) goto L6f
            goto L9f
        L6f:
            boolean r8 = r3.miniUsable
            if (r8 == 0) goto L9f
            boolean r8 = r7.isAttached()
            if (r8 == 0) goto L9f
            boolean r8 = r10.isAttached()
            if (r8 != 0) goto L80
            goto L9f
        L80:
            androidx.compose.ui.geometry.Rect r10 = r10.localBoundingBoxOf(r7, r6)     // Catch: java.lang.Throwable -> L8d
            boolean r10 = r10.m288containsk4lQ0M(r4)     // Catch: java.lang.Throwable -> L8d
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L8d
            goto L92
        L8d:
            r10 = move-exception
            kotlin.Result$Failure r10 = kotlin.ResultKt.createFailure(r10)
        L92:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r5 = r10 instanceof kotlin.Result.Failure
            if (r5 == 0) goto L99
            r10 = r4
        L99:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r6 = r10.booleanValue()
        L9f:
            if (r6 == 0) goto L21
            boolean r10 = r3.isShown()
            if (r10 == 0) goto La9
            goto L21
        La9:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r3.isShown$delegate
            r4.setValue(r10)
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r3.isPresent$delegate
            r4.setValue(r10)
            r10 = 1065353216(0x3f800000, float:1.0)
            r3.start(r10)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonora.player.ui.browse.PlayerTransition$interceptWhileClosing$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
