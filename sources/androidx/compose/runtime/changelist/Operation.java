package androidx.compose.runtime.changelist;

import androidx.collection.CircularIntArray;
import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.util.MathHelpersKt;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class Operation {
    public final int ints;
    public final int objects;

    public final class AdvanceSlotsBy extends Operation {
        public static final AdvanceSlotsBy INSTANCE = new AdvanceSlotsBy(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            slotWriter.advanceBy(circularIntArray.m2getIntw8GmfQM(0));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            return MathHelpersKt.m602equalsimpl0(i, 0) ? "distance" : super.mo239intParamNamew8GmfQM(i);
        }
    }

    public final class AppendValue extends Operation {
        public static final AppendValue INSTANCE = new AppendValue(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            Anchor anchor = (Anchor) circularIntArray.m3getObject31yXWZQ(0);
            Object m3getObject31yXWZQ = circularIntArray.m3getObject31yXWZQ(1);
            if (m3getObject31yXWZQ instanceof RememberObserverHolder) {
                ((ArrayList) nodeChain.innerCoordinator).add(((RememberObserverHolder) m3getObject31yXWZQ).wrapped);
            }
            if (slotWriter.insertCount != 0) {
                AnchoredGroupPath.composeImmediateRuntimeError("Can only append a slot if not current inserting");
                throw null;
            }
            int i = slotWriter.currentSlot;
            int i2 = slotWriter.currentSlotEnd;
            int anchorIndex = slotWriter.anchorIndex(anchor);
            int dataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(anchorIndex + 1));
            slotWriter.currentSlot = dataIndex;
            slotWriter.currentSlotEnd = dataIndex;
            slotWriter.insertSlots(1, anchorIndex);
            if (i >= dataIndex) {
                i++;
                i2++;
            }
            slotWriter.slots[dataIndex] = m3getObject31yXWZQ;
            slotWriter.currentSlot = i;
            slotWriter.currentSlotEnd = i2;
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "anchor" : MathKt.m719equalsimpl0(i, 1) ? "value" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class DeactivateCurrentGroup extends Operation {
        public static final DeactivateCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new DeactivateCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            AnchoredGroupPath.deactivateCurrentGroup(slotWriter, nodeChain);
        }
    }

    public final class Downs extends Operation {
        public static final Downs INSTANCE;

        static {
            int i = 1;
            INSTANCE = new Downs(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            Intrinsics.checkNotNull(imageLoader$Builder, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) circularIntArray.m3getObject31yXWZQ(0)) {
                imageLoader$Builder.down(obj);
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "nodes" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class EndCompositionScope extends Operation {
        public static final EndCompositionScope INSTANCE = new EndCompositionScope(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            ((Function1) circularIntArray.m3getObject31yXWZQ(0)).invoke((Composition) circularIntArray.m3getObject31yXWZQ(1));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "anchor" : MathKt.m719equalsimpl0(i, 1) ? "composition" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class EndCurrentGroup extends Operation {
        public static final EndCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EndCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            slotWriter.endGroup();
        }
    }

    public final class EndMovableContentPlacement extends Operation {
        public static final EndMovableContentPlacement INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EndMovableContentPlacement(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            Intrinsics.checkNotNull(imageLoader$Builder, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            while (true) {
                int i = slotWriter.parent;
                if ((i >= 0 || slotWriter.currentGroupEnd <= 0) && i != 0) {
                    slotWriter.skipToGroupEnd();
                    if (AnchoredGroupPath.access$isNode(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.parent))) {
                        imageLoader$Builder.up();
                    }
                    slotWriter.endGroup();
                }
            }
            slotWriter.endGroup();
        }
    }

    public final class EnsureGroupStarted extends Operation {
        public static final EnsureGroupStarted INSTANCE;

        static {
            int i = 1;
            INSTANCE = new EnsureGroupStarted(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            Anchor anchor = (Anchor) circularIntArray.m3getObject31yXWZQ(0);
            anchor.getClass();
            slotWriter.ensureStarted(slotWriter.anchorIndex(anchor));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "anchor" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class EnsureRootGroupStarted extends Operation {
        public static final EnsureRootGroupStarted INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EnsureRootGroupStarted(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            slotWriter.ensureStarted(0);
        }
    }

    public final class InsertSlots extends Operation {
        public static final InsertSlots INSTANCE = new InsertSlots(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            SlotTable slotTable = (SlotTable) circularIntArray.m3getObject31yXWZQ(1);
            Anchor anchor = (Anchor) circularIntArray.m3getObject31yXWZQ(0);
            slotWriter.beginInsert();
            anchor.getClass();
            slotWriter.moveFrom(slotTable, slotTable.anchorIndex(anchor));
            slotWriter.endInsert();
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "anchor" : MathKt.m719equalsimpl0(i, 1) ? "from" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class InsertSlotsWithFixups extends Operation {
        public static final InsertSlotsWithFixups INSTANCE = new InsertSlotsWithFixups(0, 3, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            SlotTable slotTable = (SlotTable) circularIntArray.m3getObject31yXWZQ(1);
            Anchor anchor = (Anchor) circularIntArray.m3getObject31yXWZQ(0);
            FixupList fixupList = (FixupList) circularIntArray.m3getObject31yXWZQ(2);
            SlotWriter openWriter = slotTable.openWriter();
            try {
                if (!fixupList.pendingOperations.isEmpty()) {
                    AnchoredGroupPath.composeImmediateRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                    throw null;
                }
                fixupList.operations.executeAndFlushAllPendingOperations(imageLoader$Builder, openWriter, nodeChain);
                openWriter.close(true);
                slotWriter.beginInsert();
                anchor.getClass();
                slotWriter.moveFrom(slotTable, slotTable.anchorIndex(anchor));
                slotWriter.endInsert();
            } catch (Throwable th) {
                openWriter.close(false);
                throw th;
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "anchor" : MathKt.m719equalsimpl0(i, 1) ? "from" : MathKt.m719equalsimpl0(i, 2) ? "fixups" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class MoveCurrentGroup extends Operation {
        public static final MoveCurrentGroup INSTANCE = new MoveCurrentGroup(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            Anchor anchor;
            int anchorIndex;
            int m2getIntw8GmfQM = circularIntArray.m2getIntw8GmfQM(0);
            if (!(slotWriter.insertCount == 0)) {
                AnchoredGroupPath.composeImmediateRuntimeError("Cannot move a group while inserting");
                throw null;
            }
            if (!(m2getIntw8GmfQM >= 0)) {
                AnchoredGroupPath.composeImmediateRuntimeError("Parameter offset is out of bounds");
                throw null;
            }
            if (m2getIntw8GmfQM == 0) {
                return;
            }
            int i = slotWriter.currentGroup;
            int i2 = slotWriter.parent;
            int i3 = slotWriter.currentGroupEnd;
            int i4 = i;
            while (m2getIntw8GmfQM > 0) {
                i4 += slotWriter.groups[(slotWriter.groupIndexToAddress(i4) * 5) + 3];
                if (i4 > i3) {
                    AnchoredGroupPath.composeImmediateRuntimeError("Parameter offset is out of bounds");
                    throw null;
                }
                m2getIntw8GmfQM--;
            }
            int i5 = slotWriter.groups[(slotWriter.groupIndexToAddress(i4) * 5) + 3];
            int dataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.currentGroup));
            int dataIndex2 = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i4));
            int i6 = i4 + i5;
            int dataIndex3 = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i6));
            int i7 = dataIndex3 - dataIndex2;
            slotWriter.insertSlots(i7, Math.max(slotWriter.currentGroup - 1, 0));
            slotWriter.insertGroups(i5);
            int[] iArr = slotWriter.groups;
            int groupIndexToAddress = slotWriter.groupIndexToAddress(i6) * 5;
            ArraysKt.copyInto(slotWriter.groupIndexToAddress(i) * 5, groupIndexToAddress, (i5 * 5) + groupIndexToAddress, iArr, iArr);
            if (i7 > 0) {
                Object[] objArr = slotWriter.slots;
                ArraysKt.copyInto(dataIndex, slotWriter.dataIndexToDataAddress(dataIndex2 + i7), slotWriter.dataIndexToDataAddress(dataIndex3 + i7), objArr, objArr);
            }
            int i8 = dataIndex2 + i7;
            int i9 = i8 - dataIndex;
            int i10 = slotWriter.slotsGapStart;
            int i11 = slotWriter.slotsGapLen;
            int length = slotWriter.slots.length;
            int i12 = slotWriter.slotsGapOwner;
            int i13 = i + i5;
            int i14 = i;
            while (i14 < i13) {
                int groupIndexToAddress2 = slotWriter.groupIndexToAddress(i14);
                int i15 = i13;
                int i16 = i9;
                iArr[(groupIndexToAddress2 * 5) + 4] = SlotWriter.dataIndexToDataAnchor(SlotWriter.dataIndexToDataAnchor(slotWriter.dataIndex(iArr, groupIndexToAddress2) - i9, i12 < groupIndexToAddress2 ? 0 : i10, i11, length), slotWriter.slotsGapStart, slotWriter.slotsGapLen, slotWriter.slots.length);
                i14++;
                i13 = i15;
                i9 = i16;
                i10 = i10;
                i11 = i11;
            }
            int i17 = i6 + i5;
            int size$runtime_release = slotWriter.getSize$runtime_release();
            int access$locationOf = AnchoredGroupPath.access$locationOf(slotWriter.anchors, i6, size$runtime_release);
            ArrayList arrayList = new ArrayList();
            if (access$locationOf >= 0) {
                while (access$locationOf < slotWriter.anchors.size() && (anchorIndex = slotWriter.anchorIndex((anchor = (Anchor) slotWriter.anchors.get(access$locationOf)))) >= i6 && anchorIndex < i17) {
                    arrayList.add(anchor);
                    slotWriter.anchors.remove(access$locationOf);
                }
            }
            int i18 = i - i6;
            int size = arrayList.size();
            for (int i19 = 0; i19 < size; i19++) {
                Anchor anchor2 = (Anchor) arrayList.get(i19);
                int anchorIndex2 = slotWriter.anchorIndex(anchor2) + i18;
                if (anchorIndex2 >= slotWriter.groupGapStart) {
                    anchor2.location = -(size$runtime_release - anchorIndex2);
                } else {
                    anchor2.location = anchorIndex2;
                }
                slotWriter.anchors.add(AnchoredGroupPath.access$locationOf(slotWriter.anchors, anchorIndex2, size$runtime_release), anchor2);
            }
            if (slotWriter.removeGroups(i6, i5)) {
                AnchoredGroupPath.composeImmediateRuntimeError("Unexpectedly removed anchors");
                throw null;
            }
            slotWriter.fixParentAnchorsFor(i2, slotWriter.currentGroupEnd, i);
            if (i7 > 0) {
                slotWriter.removeSlots(i8, i7, i6 - 1);
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            return MathHelpersKt.m602equalsimpl0(i, 0) ? "offset" : super.mo239intParamNamew8GmfQM(i);
        }
    }

    public final class MoveNode extends Operation {
        public static final MoveNode INSTANCE = new MoveNode(3, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            ((LayoutNode) imageLoader$Builder.options).move$ui_release(circularIntArray.m2getIntw8GmfQM(0), circularIntArray.m2getIntw8GmfQM(1), circularIntArray.m2getIntw8GmfQM(2));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            return MathHelpersKt.m602equalsimpl0(i, 0) ? "from" : MathHelpersKt.m602equalsimpl0(i, 1) ? "to" : MathHelpersKt.m602equalsimpl0(i, 2) ? "count" : super.mo239intParamNamew8GmfQM(i);
        }
    }

    public final class Remember extends Operation {
        public static final Remember INSTANCE;

        static {
            int i = 1;
            INSTANCE = new Remember(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            ((ArrayList) nodeChain.innerCoordinator).add((RememberObserver) circularIntArray.m3getObject31yXWZQ(0));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "value" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class RemoveCurrentGroup extends Operation {
        public static final RemoveCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new RemoveCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            AnchoredGroupPath.removeCurrentGroup(slotWriter, nodeChain);
        }
    }

    public final class RemoveNode extends Operation {
        public static final RemoveNode INSTANCE;

        static {
            int i = 2;
            INSTANCE = new RemoveNode(i, 0, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            ((LayoutNode) imageLoader$Builder.options).removeAt$ui_release(circularIntArray.m2getIntw8GmfQM(0), circularIntArray.m2getIntw8GmfQM(1));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            return MathHelpersKt.m602equalsimpl0(i, 0) ? "removeIndex" : MathHelpersKt.m602equalsimpl0(i, 1) ? "count" : super.mo239intParamNamew8GmfQM(i);
        }
    }

    public final class ResetSlots extends Operation {
        public static final ResetSlots INSTANCE;

        static {
            int i = 0;
            INSTANCE = new ResetSlots(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            if (slotWriter.insertCount != 0) {
                AnchoredGroupPath.composeImmediateRuntimeError("Cannot reset when inserting");
                throw null;
            }
            slotWriter.recalculateMarks();
            slotWriter.currentGroup = 0;
            slotWriter.currentGroupEnd = slotWriter.getCapacity() - slotWriter.groupGapLen;
            slotWriter.currentSlot = 0;
            slotWriter.currentSlotEnd = 0;
            slotWriter.nodeCount = 0;
        }
    }

    public final class SideEffect extends Operation {
        public static final SideEffect INSTANCE;

        static {
            int i = 1;
            INSTANCE = new SideEffect(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            ((ArrayList) nodeChain.tail).add((Function0) circularIntArray.m3getObject31yXWZQ(0));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "effect" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class SkipToEndOfCurrentGroup extends Operation {
        public static final SkipToEndOfCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new SkipToEndOfCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            slotWriter.skipToGroupEnd();
        }
    }

    public final class TrimParentValues extends Operation {
        public static final TrimParentValues INSTANCE = new TrimParentValues(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            int m2getIntw8GmfQM = circularIntArray.m2getIntw8GmfQM(0);
            int slotsSize = slotWriter.getSlotsSize();
            int i = slotWriter.parent;
            int slotIndex = slotWriter.slotIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i));
            int dataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i + 1));
            for (int max = Math.max(slotIndex, dataIndex - m2getIntw8GmfQM); max < dataIndex; max++) {
                Object obj = slotWriter.slots[slotWriter.dataIndexToDataAddress(max)];
                if (obj instanceof RememberObserverHolder) {
                    nodeChain.recordLeaving(((RememberObserverHolder) obj).wrapped, slotsSize - max, -1, -1);
                } else if (obj instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj).release();
                }
            }
            AnchoredGroupPath.runtimeCheck(m2getIntw8GmfQM > 0);
            int i2 = slotWriter.parent;
            int slotIndex2 = slotWriter.slotIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i2));
            int dataIndex2 = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i2 + 1)) - m2getIntw8GmfQM;
            AnchoredGroupPath.runtimeCheck(dataIndex2 >= slotIndex2);
            slotWriter.removeSlots(dataIndex2, m2getIntw8GmfQM, i2);
            int i3 = slotWriter.currentSlot;
            if (i3 >= slotIndex2) {
                slotWriter.currentSlot = i3 - m2getIntw8GmfQM;
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            return MathHelpersKt.m602equalsimpl0(i, 0) ? "count" : super.mo239intParamNamew8GmfQM(i);
        }
    }

    public final class UpdateAuxData extends Operation {
        public static final UpdateAuxData INSTANCE;

        static {
            int i = 1;
            INSTANCE = new UpdateAuxData(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            slotWriter.updateAux(circularIntArray.m3getObject31yXWZQ(0));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "data" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class UpdateNode extends Operation {
        public static final UpdateNode INSTANCE = new UpdateNode(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            ((Function2) circularIntArray.m3getObject31yXWZQ(1)).invoke(imageLoader$Builder.getCurrent(), circularIntArray.m3getObject31yXWZQ(0));
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            return MathKt.m719equalsimpl0(i, 0) ? "value" : MathKt.m719equalsimpl0(i, 1) ? "block" : super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class UpdateValue extends Operation {
        public static final UpdateValue INSTANCE;
        public static final UpdateValue INSTANCE$2;
        public final /* synthetic */ int $r8$classId;
        public static final UpdateValue INSTANCE$1 = new UpdateValue(1, 2, 1);
        public static final UpdateValue INSTANCE$3 = new UpdateValue(1, 2, 3);

        static {
            int i = 1;
            INSTANCE$2 = new UpdateValue(i, i, 2);
            int i2 = 1;
            INSTANCE = new UpdateValue(i2, i2, 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ UpdateValue(int i, int i2, int i3) {
            super(i, i2);
            this.$r8$classId = i3;
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            int i;
            int i2;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Object m3getObject31yXWZQ = circularIntArray.m3getObject31yXWZQ(0);
                    int m2getIntw8GmfQM = circularIntArray.m2getIntw8GmfQM(0);
                    if (m3getObject31yXWZQ instanceof RememberObserverHolder) {
                        ((ArrayList) nodeChain.innerCoordinator).add(((RememberObserverHolder) m3getObject31yXWZQ).wrapped);
                    }
                    int dataIndexToDataAddress = slotWriter.dataIndexToDataAddress(slotWriter.slotIndexOfGroupSlotIndex(slotWriter.currentGroup, m2getIntw8GmfQM));
                    Object[] objArr = slotWriter.slots;
                    Object obj = objArr[dataIndexToDataAddress];
                    objArr[dataIndexToDataAddress] = m3getObject31yXWZQ;
                    if (!(obj instanceof RememberObserverHolder)) {
                        if (obj instanceof RecomposeScopeImpl) {
                            ((RecomposeScopeImpl) obj).release();
                            break;
                        }
                    } else {
                        nodeChain.recordLeaving(((RememberObserverHolder) obj).wrapped, slotWriter.getSlotsSize() - slotWriter.slotIndexOfGroupSlotIndex(slotWriter.currentGroup, m2getIntw8GmfQM), -1, -1);
                        break;
                    }
                    break;
                case 1:
                    Object invoke = ((Function0) circularIntArray.m3getObject31yXWZQ(0)).invoke();
                    Anchor anchor = (Anchor) circularIntArray.m3getObject31yXWZQ(1);
                    circularIntArray.m2getIntw8GmfQM(0);
                    Intrinsics.checkNotNull(imageLoader$Builder, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                    anchor.getClass();
                    slotWriter.updateNodeOfGroup(slotWriter.anchorIndex(anchor), invoke);
                    imageLoader$Builder.getClass();
                    imageLoader$Builder.down(invoke);
                    break;
                case 2:
                    Anchor anchor2 = (Anchor) circularIntArray.m3getObject31yXWZQ(0);
                    int m2getIntw8GmfQM2 = circularIntArray.m2getIntw8GmfQM(0);
                    imageLoader$Builder.up();
                    anchor2.getClass();
                    Object node = slotWriter.node(slotWriter.anchorIndex(anchor2));
                    imageLoader$Builder.getClass();
                    ((LayoutNode) imageLoader$Builder.options).insertAt$ui_release(m2getIntw8GmfQM2, (LayoutNode) node);
                    break;
                default:
                    Object m3getObject31yXWZQ2 = circularIntArray.m3getObject31yXWZQ(0);
                    Anchor anchor3 = (Anchor) circularIntArray.m3getObject31yXWZQ(1);
                    int m2getIntw8GmfQM3 = circularIntArray.m2getIntw8GmfQM(0);
                    if (m3getObject31yXWZQ2 instanceof RememberObserverHolder) {
                        ((ArrayList) nodeChain.innerCoordinator).add(((RememberObserverHolder) m3getObject31yXWZQ2).wrapped);
                    }
                    int anchorIndex = slotWriter.anchorIndex(anchor3);
                    int dataIndexToDataAddress2 = slotWriter.dataIndexToDataAddress(slotWriter.slotIndexOfGroupSlotIndex(anchorIndex, m2getIntw8GmfQM3));
                    Object[] objArr2 = slotWriter.slots;
                    Object obj2 = objArr2[dataIndexToDataAddress2];
                    objArr2[dataIndexToDataAddress2] = m3getObject31yXWZQ2;
                    if (!(obj2 instanceof RememberObserverHolder)) {
                        if (obj2 instanceof RecomposeScopeImpl) {
                            ((RecomposeScopeImpl) obj2).release();
                            break;
                        }
                    } else {
                        int slotsSize = slotWriter.getSlotsSize() - slotWriter.slotIndexOfGroupSlotIndex(anchorIndex, m2getIntw8GmfQM3);
                        RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj2;
                        Anchor anchor4 = rememberObserverHolder.after;
                        if (anchor4 == null || !anchor4.getValid()) {
                            i = -1;
                            i2 = -1;
                        } else {
                            i = slotWriter.anchorIndex(anchor4);
                            i2 = slotWriter.getSlotsSize() - slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.groupSize(i) + i));
                        }
                        nodeChain.recordLeaving(rememberObserverHolder.wrapped, slotsSize, i, i2);
                        break;
                    }
                    break;
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (!MathHelpersKt.m602equalsimpl0(i, 0)) {
                        break;
                    }
                    break;
                case 1:
                    if (!MathHelpersKt.m602equalsimpl0(i, 0)) {
                        break;
                    }
                    break;
                case 2:
                    if (!MathHelpersKt.m602equalsimpl0(i, 0)) {
                        break;
                    }
                    break;
                default:
                    if (!MathHelpersKt.m602equalsimpl0(i, 0)) {
                        break;
                    }
                    break;
            }
            return super.mo239intParamNamew8GmfQM(i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public final String mo240objectParamName31yXWZQ(int i) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (!MathKt.m719equalsimpl0(i, 0)) {
                        break;
                    }
                    break;
                case 1:
                    if (!MathKt.m719equalsimpl0(i, 0)) {
                        if (!MathKt.m719equalsimpl0(i, 1)) {
                            break;
                        }
                    }
                    break;
                case 2:
                    if (!MathKt.m719equalsimpl0(i, 0)) {
                        break;
                    }
                    break;
                default:
                    if (!MathKt.m719equalsimpl0(i, 0)) {
                        if (!MathKt.m719equalsimpl0(i, 1)) {
                            break;
                        }
                    }
                    break;
            }
            return super.mo240objectParamName31yXWZQ(i);
        }
    }

    public final class Ups extends Operation {
        public static final Ups INSTANCE = new Ups(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            int m2getIntw8GmfQM = circularIntArray.m2getIntw8GmfQM(0);
            for (int i = 0; i < m2getIntw8GmfQM; i++) {
                imageLoader$Builder.up();
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public final String mo239intParamNamew8GmfQM(int i) {
            return MathHelpersKt.m602equalsimpl0(i, 0) ? "count" : super.mo239intParamNamew8GmfQM(i);
        }
    }

    public final class UseCurrentNode extends Operation {
        public static final UseCurrentNode INSTANCE;

        static {
            int i = 0;
            INSTANCE = new UseCurrentNode(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain) {
            Object current = imageLoader$Builder.getCurrent();
            Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback");
            ((ComposeNodeLifecycleCallback) current).onReuse();
        }
    }

    public Operation(int i, int i2) {
        this.ints = i;
        this.objects = i2;
    }

    public abstract void execute(CircularIntArray circularIntArray, ImageLoader$Builder imageLoader$Builder, SlotWriter slotWriter, NodeChain nodeChain);

    /* renamed from: intParamName-w8GmfQM, reason: not valid java name */
    public String mo239intParamNamew8GmfQM(int i) {
        return "IntParameter(" + i + ')';
    }

    /* renamed from: objectParamName-31yXWZQ, reason: not valid java name */
    public String mo240objectParamName31yXWZQ(int i) {
        return "ObjectParameter(" + i + ')';
    }

    public final String toString() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public /* synthetic */ Operation(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
