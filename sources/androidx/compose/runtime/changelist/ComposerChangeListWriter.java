package androidx.compose.runtime.changelist;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.changelist.Operation;
import androidx.tracing.Trace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ComposerChangeListWriter {
    public ChangeList changeList;
    public final ComposerImpl composer;
    public int moveCount;
    public int pendingUps;
    public boolean startedGroup;
    public int writersReaderDelta;
    public final IntStack startedGroups = new IntStack();
    public final boolean implicitRootStart = true;
    public final Stack pendingDownNodes = new Stack(0);
    public int removeFrom = -1;
    public int moveFrom = -1;
    public int moveTo = -1;

    public ComposerChangeListWriter(ComposerImpl composerImpl, ChangeList changeList) {
        this.composer = composerImpl;
        this.changeList = changeList;
    }

    public final void moveUp() {
        realizeNodeMovementOperations();
        Stack stack = this.pendingDownNodes;
        if (stack.backing.isEmpty()) {
            this.pendingUps++;
        } else {
            stack.backing.remove(r2.size() - 1);
        }
    }

    public final void pushPendingUpsAndDowns() {
        int i = this.pendingUps;
        if (i > 0) {
            ChangeList changeList = this.changeList;
            changeList.getClass();
            Operation.Ups ups = Operation.Ups.INSTANCE;
            Operations operations = changeList.operations;
            operations.pushOp(ups);
            Trace.m644setIntA6tL2VI(operations, 0, i);
            int i2 = operations.pushedIntMask;
            int i3 = ups.ints;
            int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i3);
            int i4 = ups.objects;
            if (i2 != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i4)) {
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                for (int i6 = 0; i6 < i3; i6++) {
                    if (((1 << i6) & operations.pushedIntMask) != 0) {
                        if (i5 > 0) {
                            sb.append(", ");
                        }
                        sb.append(ups.mo239intParamNamew8GmfQM(i6));
                        i5++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                int i7 = 0;
                int i8 = 0;
                while (i7 < i4) {
                    int i9 = i4;
                    if (((1 << i7) & operations.pushedObjectMask) != 0) {
                        if (i5 > 0) {
                            m.append(", ");
                        }
                        m.append(ups.mo240objectParamName31yXWZQ(i7));
                        i8++;
                    }
                    i7++;
                    i4 = i9;
                }
                String sb3 = m.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(ups);
                sb4.append(". Not all arguments were provided. Missing ");
                Scale$$ExternalSyntheticOutline0.m(sb4, i5, " int arguments (", sb2, ") and ");
                Scale$$ExternalSyntheticOutline0.m$1(sb4, i8, " object arguments (", sb3, ").");
                throw null;
            }
            this.pendingUps = 0;
        }
        Stack stack = this.pendingDownNodes;
        if (stack.backing.isEmpty()) {
            return;
        }
        ChangeList changeList2 = this.changeList;
        ArrayList arrayList = stack.backing;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = arrayList.get(i10);
        }
        changeList2.getClass();
        if (size != 0) {
            Operation.Downs downs = Operation.Downs.INSTANCE;
            Operations operations2 = changeList2.operations;
            operations2.pushOp(downs);
            Trace.m645setObjectDKhxnng(operations2, 0, objArr);
            int i11 = operations2.pushedIntMask;
            int i12 = downs.ints;
            int access$createExpectedArgMask2 = Operations.access$createExpectedArgMask(operations2, i12);
            int i13 = downs.objects;
            if (i11 != access$createExpectedArgMask2 || operations2.pushedObjectMask != Operations.access$createExpectedArgMask(operations2, i13)) {
                StringBuilder sb5 = new StringBuilder();
                int i14 = 0;
                for (int i15 = 0; i15 < i12; i15++) {
                    if (((1 << i15) & operations2.pushedIntMask) != 0) {
                        if (i14 > 0) {
                            sb5.append(", ");
                        }
                        sb5.append(downs.mo239intParamNamew8GmfQM(i15));
                        i14++;
                    }
                }
                String sb6 = sb5.toString();
                StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
                int i16 = 0;
                int i17 = 0;
                while (i16 < i13) {
                    int i18 = i13;
                    if (((1 << i16) & operations2.pushedObjectMask) != 0) {
                        if (i14 > 0) {
                            m2.append(", ");
                        }
                        m2.append(downs.mo240objectParamName31yXWZQ(i16));
                        i17++;
                    }
                    i16++;
                    i13 = i18;
                }
                String sb7 = m2.toString();
                Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb8 = new StringBuilder("Error while pushing ");
                sb8.append(downs);
                sb8.append(". Not all arguments were provided. Missing ");
                Scale$$ExternalSyntheticOutline0.m(sb8, i14, " int arguments (", sb6, ") and ");
                Scale$$ExternalSyntheticOutline0.m$1(sb8, i17, " object arguments (", sb7, ").");
                throw null;
            }
        }
        arrayList.clear();
    }

    public final void realizeNodeMovementOperations() {
        int i = this.moveCount;
        if (i > 0) {
            int i2 = this.removeFrom;
            if (i2 >= 0) {
                pushPendingUpsAndDowns();
                ChangeList changeList = this.changeList;
                changeList.getClass();
                Operation.RemoveNode removeNode = Operation.RemoveNode.INSTANCE;
                Operations operations = changeList.operations;
                operations.pushOp(removeNode);
                Trace.m644setIntA6tL2VI(operations, 0, i2);
                Trace.m644setIntA6tL2VI(operations, 1, i);
                int i3 = operations.pushedIntMask;
                int i4 = removeNode.ints;
                int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i4);
                int i5 = removeNode.objects;
                if (i3 != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i4; i7++) {
                        if (((1 << i7) & operations.pushedIntMask) != 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(removeNode.mo239intParamNamew8GmfQM(i7));
                            i6++;
                        }
                    }
                    String sb2 = sb.toString();
                    StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                    int i8 = 0;
                    int i9 = 0;
                    while (i9 < i5) {
                        int i10 = i5;
                        if (((1 << i9) & operations.pushedObjectMask) != 0) {
                            if (i6 > 0) {
                                m.append(", ");
                            }
                            m.append(removeNode.mo240objectParamName31yXWZQ(i9));
                            i8++;
                        }
                        i9++;
                        i5 = i10;
                    }
                    String sb3 = m.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(removeNode);
                    sb4.append(". Not all arguments were provided. Missing ");
                    Scale$$ExternalSyntheticOutline0.m(sb4, i6, " int arguments (", sb2, ") and ");
                    Scale$$ExternalSyntheticOutline0.m$1(sb4, i8, " object arguments (", sb3, ").");
                    throw null;
                }
                this.removeFrom = -1;
            } else {
                int i11 = this.moveTo;
                int i12 = this.moveFrom;
                pushPendingUpsAndDowns();
                ChangeList changeList2 = this.changeList;
                changeList2.getClass();
                Operation.MoveNode moveNode = Operation.MoveNode.INSTANCE;
                Operations operations2 = changeList2.operations;
                operations2.pushOp(moveNode);
                Trace.m644setIntA6tL2VI(operations2, 1, i11);
                Trace.m644setIntA6tL2VI(operations2, 0, i12);
                Trace.m644setIntA6tL2VI(operations2, 2, i);
                int i13 = operations2.pushedIntMask;
                int i14 = moveNode.ints;
                int access$createExpectedArgMask2 = Operations.access$createExpectedArgMask(operations2, i14);
                int i15 = moveNode.objects;
                if (i13 != access$createExpectedArgMask2 || operations2.pushedObjectMask != Operations.access$createExpectedArgMask(operations2, i15)) {
                    StringBuilder sb5 = new StringBuilder();
                    int i16 = 0;
                    for (int i17 = 0; i17 < i14; i17++) {
                        if (((1 << i17) & operations2.pushedIntMask) != 0) {
                            if (i16 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(moveNode.mo239intParamNamew8GmfQM(i17));
                            i16++;
                        }
                    }
                    String sb6 = sb5.toString();
                    StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < i15) {
                        int i20 = i15;
                        if (((1 << i18) & operations2.pushedObjectMask) != 0) {
                            if (i16 > 0) {
                                m2.append(", ");
                            }
                            m2.append(moveNode.mo240objectParamName31yXWZQ(i18));
                            i19++;
                        }
                        i18++;
                        i15 = i20;
                    }
                    String sb7 = m2.toString();
                    Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb8 = new StringBuilder("Error while pushing ");
                    sb8.append(moveNode);
                    sb8.append(". Not all arguments were provided. Missing ");
                    Scale$$ExternalSyntheticOutline0.m(sb8, i16, " int arguments (", sb6, ") and ");
                    Scale$$ExternalSyntheticOutline0.m$1(sb8, i19, " object arguments (", sb7, ").");
                    throw null;
                }
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    public final void realizeOperationLocation(boolean z) {
        ComposerImpl composerImpl = this.composer;
        int i = z ? composerImpl.reader.parent : composerImpl.reader.currentGroup;
        int i2 = i - this.writersReaderDelta;
        if (!(i2 >= 0)) {
            AnchoredGroupPath.composeImmediateRuntimeError("Tried to seek backward");
            throw null;
        }
        if (i2 > 0) {
            ChangeList changeList = this.changeList;
            changeList.getClass();
            Operation.AdvanceSlotsBy advanceSlotsBy = Operation.AdvanceSlotsBy.INSTANCE;
            Operations operations = changeList.operations;
            operations.pushOp(advanceSlotsBy);
            Trace.m644setIntA6tL2VI(operations, 0, i2);
            int i3 = operations.pushedIntMask;
            int i4 = advanceSlotsBy.ints;
            int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i4);
            int i5 = advanceSlotsBy.objects;
            if (i3 == access$createExpectedArgMask && operations.pushedObjectMask == Operations.access$createExpectedArgMask(operations, i5)) {
                this.writersReaderDelta = i;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & operations.pushedIntMask) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(advanceSlotsBy.mo239intParamNamew8GmfQM(i7));
                    i6++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                if (((1 << i9) & operations.pushedObjectMask) != 0) {
                    if (i6 > 0) {
                        m.append(", ");
                    }
                    m.append(advanceSlotsBy.mo240objectParamName31yXWZQ(i9));
                    i8++;
                }
            }
            String sb3 = m.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(advanceSlotsBy);
            sb4.append(". Not all arguments were provided. Missing ");
            Scale$$ExternalSyntheticOutline0.m(sb4, i6, " int arguments (", sb2, ") and ");
            Scale$$ExternalSyntheticOutline0.m$1(sb4, i8, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void removeNode(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                AnchoredGroupPath.composeImmediateRuntimeError("Invalid remove index " + i);
                throw null;
            }
            if (this.removeFrom == i) {
                this.moveCount += i2;
                return;
            }
            realizeNodeMovementOperations();
            this.removeFrom = i;
            this.moveCount = i2;
        }
    }
}
