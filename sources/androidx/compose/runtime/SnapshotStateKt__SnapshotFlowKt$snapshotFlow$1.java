package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes.dex */
public final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function0 $block;
    public /* synthetic */ Object L$0;
    public MutableScatterSet L$1;
    public Function1 L$2;
    public Channel L$3;
    public Snapshot$Companion$$ExternalSyntheticLambda0 L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(this.$block, continuation);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dd A[Catch: all -> 0x0028, TryCatch #4 {all -> 0x0028, blocks: (B:8:0x0020, B:11:0x00c3, B:15:0x00d8, B:17:0x00dd, B:20:0x00e8, B:22:0x00fd, B:24:0x0109, B:26:0x0113, B:31:0x0148, B:34:0x0152, B:39:0x0159, B:45:0x0171, B:47:0x017a, B:60:0x01a5, B:61:0x01a8, B:65:0x0122, B:72:0x0136, B:82:0x0041, B:85:0x0056, B:92:0x0095, B:98:0x00aa, B:108:0x01b9, B:109:0x01bc, B:41:0x0166, B:44:0x016e, B:56:0x01a0, B:57:0x01a3, B:43:0x016a, B:94:0x009f, B:97:0x00a7, B:105:0x01b4, B:106:0x01b7, B:96:0x00a3), top: B:2:0x000a, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a9 A[LOOP:0: B:16:0x00db->B:36:0x01a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0157 A[EDGE_INSN: B:37:0x0157->B:38:0x0157 BREAK  A[LOOP:0: B:16:0x00db->B:36:0x01a9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0159 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #4 {all -> 0x0028, blocks: (B:8:0x0020, B:11:0x00c3, B:15:0x00d8, B:17:0x00dd, B:20:0x00e8, B:22:0x00fd, B:24:0x0109, B:26:0x0113, B:31:0x0148, B:34:0x0152, B:39:0x0159, B:45:0x0171, B:47:0x017a, B:60:0x01a5, B:61:0x01a8, B:65:0x0122, B:72:0x0136, B:82:0x0041, B:85:0x0056, B:92:0x0095, B:98:0x00aa, B:108:0x01b9, B:109:0x01bc, B:41:0x0166, B:44:0x016e, B:56:0x01a0, B:57:0x01a3, B:43:0x016a, B:94:0x009f, B:97:0x00a7, B:105:0x01b4, B:106:0x01b7, B:96:0x00a3), top: B:2:0x000a, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0192 -> B:10:0x0193). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
