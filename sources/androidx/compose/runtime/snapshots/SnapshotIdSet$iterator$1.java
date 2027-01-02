package androidx.compose.runtime.snapshots;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceBuilderIterator;

/* loaded from: classes.dex */
public final class SnapshotIdSet$iterator$1 extends RestrictedSuspendLambda implements Function2 {
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public int[] L$1;
    public int label;
    public final /* synthetic */ SnapshotIdSet this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotIdSet$iterator$1(SnapshotIdSet snapshotIdSet, Continuation continuation) {
        super(2, continuation);
        this.this$0 = snapshotIdSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SnapshotIdSet$iterator$1 snapshotIdSet$iterator$1 = new SnapshotIdSet$iterator$1(this.this$0, continuation);
        snapshotIdSet$iterator$1.L$0 = obj;
        return snapshotIdSet$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapshotIdSet$iterator$1) create((SequenceBuilderIterator) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00c8 -> B:7:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:20:0x0098). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SequenceBuilderIterator sequenceBuilderIterator;
        int[] iArr;
        int length;
        int i;
        SequenceBuilderIterator sequenceBuilderIterator2;
        int i2;
        SequenceBuilderIterator sequenceBuilderIterator3;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.label;
        SnapshotIdSet snapshotIdSet = this.this$0;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceBuilderIterator = (SequenceBuilderIterator) this.L$0;
            iArr = snapshotIdSet.belowBound;
            if (iArr != null) {
                length = iArr.length;
                i = 0;
            }
            if (snapshotIdSet.lowerSet != 0) {
                sequenceBuilderIterator2 = sequenceBuilderIterator;
                i2 = 0;
                if (i2 >= 64) {
                }
            }
            if (snapshotIdSet.upperSet != 0) {
            }
            return Unit.INSTANCE;
        }
        if (i4 == 1) {
            length = this.I$1;
            int i5 = this.I$0;
            iArr = this.L$1;
            sequenceBuilderIterator = (SequenceBuilderIterator) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = i5 + 1;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = this.I$0;
                sequenceBuilderIterator3 = (SequenceBuilderIterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = i6;
                i3++;
                if (i3 < 64) {
                    if ((snapshotIdSet.upperSet & (1 << i3)) != 0) {
                        Integer num = new Integer(i3 + 64 + snapshotIdSet.lowerBound);
                        this.L$0 = sequenceBuilderIterator3;
                        this.L$1 = null;
                        this.I$0 = i3;
                        this.label = 3;
                        sequenceBuilderIterator3.yield(num, this);
                        return coroutineSingletons;
                    }
                    i3++;
                    if (i3 < 64) {
                    }
                }
                return Unit.INSTANCE;
            }
            i2 = this.I$0;
            sequenceBuilderIterator2 = (SequenceBuilderIterator) this.L$0;
            ResultKt.throwOnFailure(obj);
            char c = 2;
            i2++;
            if (i2 >= 64) {
                sequenceBuilderIterator = sequenceBuilderIterator2;
                if (snapshotIdSet.upperSet != 0) {
                    sequenceBuilderIterator3 = sequenceBuilderIterator;
                    i3 = 0;
                    if (i3 < 64) {
                    }
                }
                return Unit.INSTANCE;
            }
            if ((snapshotIdSet.lowerSet & (1 << i2)) != 0) {
                Integer num2 = new Integer(snapshotIdSet.lowerBound + i2);
                this.L$0 = sequenceBuilderIterator2;
                this.L$1 = null;
                this.I$0 = i2;
                this.label = 2;
                sequenceBuilderIterator2.yield(num2, this);
                return coroutineSingletons;
            }
            c = 2;
            i2++;
            if (i2 >= 64) {
            }
        }
        if (i < length) {
            Integer num3 = new Integer(iArr[i]);
            this.L$0 = sequenceBuilderIterator;
            this.L$1 = iArr;
            this.I$0 = i;
            this.I$1 = length;
            this.label = 1;
            sequenceBuilderIterator.yield(num3, this);
            return coroutineSingletons;
        }
        if (snapshotIdSet.lowerSet != 0) {
        }
        if (snapshotIdSet.upperSet != 0) {
        }
        return Unit.INSTANCE;
    }
}
