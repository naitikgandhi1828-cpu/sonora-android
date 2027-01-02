package androidx.compose.ui.node;

import androidx.collection.MutableObjectFloatMap;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OuterPlacementScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.media3.extractor.ts.TsUtil;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class LookaheadCapablePlaceable extends Placeable implements MotionReferencePlacementDelegate, MeasureScope {
    public boolean isPlacedUnderMotionFrameOfReference;
    public boolean isPlacingForAlignment;
    public boolean isShallowPlacing;
    public final OuterPlacementScope placementScope = new OuterPlacementScope(1, this);
    public MutableObjectFloatMap rulerValues;
    public MutableObjectFloatMap rulerValuesCache;

    public static void invalidateAlignmentLinesFromPositionChange(NodeCoordinator nodeCoordinator) {
        LookaheadAlignmentLines lookaheadAlignmentLines;
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.wrapped;
        LayoutNode layoutNode = nodeCoordinator2 != null ? nodeCoordinator2.layoutNode : null;
        LayoutNode layoutNode2 = nodeCoordinator.layoutNode;
        if (!Intrinsics.areEqual(layoutNode, layoutNode2)) {
            layoutNode2.layoutDelegate.measurePassDelegate.alignmentLines.onAlignmentsChanged();
            return;
        }
        AlignmentLinesOwner parentAlignmentLinesOwner = layoutNode2.layoutDelegate.measurePassDelegate.getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null || (lookaheadAlignmentLines = ((LayoutNodeLayoutDelegate.MeasurePassDelegate) parentAlignmentLinesOwner).alignmentLines) == null) {
            return;
        }
        lookaheadAlignmentLines.onAlignmentsChanged();
    }

    public abstract int calculateAlignmentLine(HorizontalAlignmentLine horizontalAlignmentLine);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02c8, code lost:
    
        r13 = r12.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02ce, code lost:
    
        r13 = r13 * (-862048943);
        r13 = r13 ^ (r13 << 16);
        r15 = r1.findFirstAvailableSlot(r13 >>> 7);
        r24 = r8;
        r7 = r13 & 127;
        r13 = r15 >> 3;
        r29 = (r15 & 7) << 3;
        r36 = r2;
        r39 = r3;
        r2 = (r0[r13] & (~(255 << r29))) | (r7 << r29);
        r0[r13] = r2;
        r0[(((r15 - 7) & r10) + (r10 & 7)) >> 3] = r2;
        r6[r15] = r12;
        r24[r15] = r4[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x030e, code lost:
    
        r11 = r11 + 1;
        r8 = r24;
        r2 = r36;
        r3 = r39;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02cd, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0308, code lost:
    
        r36 = r2;
        r39 = r3;
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x011c, code lost:
    
        r49 = r0;
        r1 = r2;
        r37 = r3;
        r42 = r7;
        r14 = r10;
        r47 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        r36 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fe, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0100, code lost:
    
        r4 = r2.findFirstAvailableSlot(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0106, code lost:
    
        if (r2.growthLimit != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011a, code lost:
    
        if (((r2.metadata[r4 >> 3] >> ((r4 & 7) << 3)) & 255) != 254) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0128, code lost:
    
        r4 = r2._capacity;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012c, code lost:
    
        if (r4 <= 8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013e, code lost:
    
        if (java.lang.Long.compareUnsigned(r2._size * 32, r4 * 25) > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0140, code lost:
    
        r4 = r2.metadata;
        r5 = r2._capacity;
        r6 = r2.keys;
        r13 = r2.values;
        androidx.collection.ScatterMapKt.convertMetadataForCleanup(r4, r5);
        r37 = r3;
        r3 = -1;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014f, code lost:
    
        if (r15 == r5) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0151, code lost:
    
        r24 = r15 >> 3;
        r29 = (r15 & 7) << 3;
        r39 = (r4[r24] >> r29) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0163, code lost:
    
        if (r39 != 128) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0171, code lost:
    
        if (r39 == 254) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0176, code lost:
    
        r36 = r6[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0178, code lost:
    
        if (r36 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x017a, code lost:
    
        r36 = r36.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0181, code lost:
    
        r36 = r36 * (-862048943);
        r14 = (r36 ^ (r36 << 16)) >>> 7;
        r40 = r2.findFirstAvailableSlot(r14);
        r14 = r14 & r5;
        r42 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a4, code lost:
    
        if ((((r40 - r14) & r5) / 8) != (((r15 - r14) & r5) / 8)) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01d3, code lost:
    
        r49 = r0;
        r14 = r10;
        r47 = r11;
        r0 = r40 >> 3;
        r10 = r4[r0];
        r1 = (r40 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ea, code lost:
    
        if (((r10 >> r1) & 255) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ec, code lost:
    
        r41 = r2;
        r4[r0] = ((~(255 << r1)) & r10) | ((r36 & 127) << r1);
        r4[r24] = (r4[r24] & (~(255 << r29))) | (128 << r29);
        r6[r40] = r6[r15];
        r6[r15] = null;
        r13[r40] = r13[r15];
        r13[r15] = 0.0f;
        r51 = r8;
        r2 = r13;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0252, code lost:
    
        r4[r4.length - 1] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r13 = r2;
        r10 = r14;
        r2 = r41;
        r7 = r42;
        r11 = r47;
        r0 = r49;
        r8 = r51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x021c, code lost:
    
        r41 = r2;
        r51 = r8;
        r2 = r13;
        r4[r0] = ((r36 & 127) << r1) | (r10 & (~(255 << r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0230, code lost:
    
        if (r3 != (-1)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0232, code lost:
    
        r3 = androidx.collection.ScatterMapKt.findEmptySlot(r4, r15 + 1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0238, code lost:
    
        r6[r3] = r6[r40];
        r6[r40] = r6[r15];
        r6[r15] = r6[r3];
        r2[r3] = r2[r40];
        r2[r40] = r2[r15];
        r2[r15] = r2[r3];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a6, code lost:
    
        r4[r24] = (r4[r24] & (~(255 << r29))) | ((r36 & 127) << r29);
        r4[r4.length - 1] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r10 = r10;
        r7 = r42;
        r11 = r11;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017f, code lost:
    
        r36 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0173, code lost:
    
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0165, code lost:
    
        r53 = r15;
        r15 = r15 + 1;
        r3 = r53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x026e, code lost:
    
        r49 = r0;
        r1 = r2;
        r42 = r7;
        r51 = r8;
        r14 = r10;
        r47 = r11;
        r1.growthLimit = androidx.collection.ScatterMapKt.loadedCapacity(r1._capacity) - r1._size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0318, code lost:
    
        r4 = r1.findFirstAvailableSlot(r51);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x031c, code lost:
    
        r1._size++;
        r0 = r1.growthLimit;
        r2 = r1.metadata;
        r3 = r4 >> 3;
        r5 = r2[r3];
        r7 = (r4 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0337, code lost:
    
        if (((r5 >> r7) & 255) != 128) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x033a, code lost:
    
        r32 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x033c, code lost:
    
        r1.growthLimit = r0 - r32;
        r0 = r1._capacity;
        r5 = (r5 & (~(255 << r7))) | (r49 << r7);
        r2[r3] = r5;
        r2[(((r4 - 7) & r0) + (r0 & 7)) >> 3] = r5;
        r0 = ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0288, code lost:
    
        r49 = r0;
        r1 = r2;
        r37 = r3;
        r42 = r7;
        r51 = r8;
        r14 = r10;
        r47 = r11;
        r7 = 0;
        r0 = androidx.collection.ScatterMapKt.nextCapacity(r1._capacity);
        r2 = r1.metadata;
        r3 = r1.keys;
        r4 = r1.values;
        r5 = r1._capacity;
        r1.initializeStorage(r0);
        r0 = r1.metadata;
        r6 = r1.keys;
        r8 = r1.values;
        r10 = r1._capacity;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02af, code lost:
    
        if (r11 >= r5) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02c2, code lost:
    
        if (((r2[r11 >> 3] >> ((r11 & 7) << 3)) & 255) >= 128) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02c4, code lost:
    
        r12 = r3[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02c6, code lost:
    
        if (r12 == null) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void captureRulers(PlaceableResult placeableResult) {
        MutableObjectFloatMap mutableObjectFloatMap;
        MutableObjectFloatMap mutableObjectFloatMap2;
        LookaheadCapablePlaceable parent;
        OwnerSnapshotObserver snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        MutableObjectFloatMap mutableObjectFloatMap3;
        MutableObjectFloatMap mutableObjectFloatMap4;
        Object[] objArr2;
        float[] fArr2;
        long[] jArr2;
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.isPlacingForAlignment || placeableResult.result.getRulers() == null) {
            return;
        }
        MutableObjectFloatMap mutableObjectFloatMap5 = this.rulerValuesCache;
        if (mutableObjectFloatMap5 == null) {
            mutableObjectFloatMap5 = new MutableObjectFloatMap();
            this.rulerValuesCache = mutableObjectFloatMap5;
        }
        MutableObjectFloatMap mutableObjectFloatMap6 = this.rulerValues;
        if (mutableObjectFloatMap6 == null) {
            mutableObjectFloatMap6 = new MutableObjectFloatMap();
            this.rulerValues = mutableObjectFloatMap6;
        }
        Object[] objArr3 = mutableObjectFloatMap6.keys;
        float[] fArr3 = mutableObjectFloatMap6.values;
        long[] jArr3 = mutableObjectFloatMap6.metadata;
        int length = jArr3.length - 2;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i8 = 8;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j3 = jArr3[i9];
                if ((((~j3) << c) & j3 & j2) != j2) {
                    int i10 = 8 - ((~(i9 - length)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j3 & 255) < 128) {
                            int i12 = (i9 << 3) + i11;
                            Object obj = objArr3[i12];
                            float f = fArr3[i12];
                            int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                            int i13 = hashCode ^ (hashCode << 16);
                            int i14 = i13 >>> 7;
                            int i15 = i13 & 127;
                            objArr2 = objArr3;
                            int i16 = mutableObjectFloatMap5._capacity;
                            int i17 = i14 & i16;
                            fArr2 = fArr3;
                            int i18 = 0;
                            while (true) {
                                long[] jArr4 = mutableObjectFloatMap5.metadata;
                                int i19 = i17 >> 3;
                                jArr2 = jArr3;
                                int i20 = (i17 & 7) << 3;
                                int i21 = 1;
                                long j4 = (jArr4[i19] >>> i20) | ((jArr4[i19 + 1] << (64 - i20)) & ((-i20) >> 63));
                                long j5 = i15;
                                i3 = i10;
                                i4 = i11;
                                long j6 = j4 ^ (j5 * 72340172838076673L);
                                long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                                while (true) {
                                    if (j7 == 0) {
                                        break;
                                    }
                                    int numberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j7) >> 3)) & i16;
                                    int i22 = i15;
                                    if (Intrinsics.areEqual(mutableObjectFloatMap5.keys[numberOfTrailingZeros], obj)) {
                                        mutableObjectFloatMap3 = mutableObjectFloatMap5;
                                        mutableObjectFloatMap4 = mutableObjectFloatMap6;
                                        i = length;
                                        i5 = i9;
                                        j = j3;
                                        i7 = numberOfTrailingZeros;
                                        break;
                                    }
                                    j7 &= j7 - 1;
                                    i15 = i22;
                                }
                                i18 += 8;
                                i17 = (i17 + i18) & i16;
                                mutableObjectFloatMap5 = mutableObjectFloatMap5;
                                i10 = i3;
                                jArr3 = jArr2;
                                i15 = i6;
                                i11 = i4;
                            }
                            if (i7 < 0) {
                                i7 = ~i7;
                            }
                            mutableObjectFloatMap3.keys[i7] = obj;
                            mutableObjectFloatMap3.values[i7] = f;
                            i2 = 8;
                        } else {
                            mutableObjectFloatMap3 = mutableObjectFloatMap5;
                            mutableObjectFloatMap4 = mutableObjectFloatMap6;
                            objArr2 = objArr3;
                            fArr2 = fArr3;
                            jArr2 = jArr3;
                            i = length;
                            i2 = i8;
                            j = j3;
                            i3 = i10;
                            i4 = i11;
                            i5 = i9;
                        }
                        j3 = j >> i2;
                        i8 = i2;
                        i9 = i5;
                        objArr3 = objArr2;
                        fArr3 = fArr2;
                        i10 = i3;
                        jArr3 = jArr2;
                        mutableObjectFloatMap6 = mutableObjectFloatMap4;
                        length = i;
                        i11 = i4 + 1;
                        mutableObjectFloatMap5 = mutableObjectFloatMap3;
                    }
                    mutableObjectFloatMap = mutableObjectFloatMap5;
                    mutableObjectFloatMap2 = mutableObjectFloatMap6;
                    objArr = objArr3;
                    fArr = fArr3;
                    jArr = jArr3;
                    int i23 = length;
                    int i24 = i9;
                    if (i10 != i8) {
                        break;
                    }
                    i9 = i24;
                    length = i23;
                } else {
                    mutableObjectFloatMap = mutableObjectFloatMap5;
                    mutableObjectFloatMap2 = mutableObjectFloatMap6;
                    objArr = objArr3;
                    fArr = fArr3;
                    jArr = jArr3;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                mutableObjectFloatMap5 = mutableObjectFloatMap;
                objArr3 = objArr;
                fArr3 = fArr;
                jArr3 = jArr;
                mutableObjectFloatMap6 = mutableObjectFloatMap2;
                i8 = 8;
                c = 7;
                j2 = -9187201950435737472L;
            }
        } else {
            mutableObjectFloatMap = mutableObjectFloatMap5;
            mutableObjectFloatMap2 = mutableObjectFloatMap6;
        }
        mutableObjectFloatMap2.clear();
        AndroidComposeView androidComposeView = getLayoutNode().owner;
        if (androidComposeView != null && (snapshotObserver = androidComposeView.getSnapshotObserver()) != null) {
            snapshotObserver.observeReads$ui_release(placeableResult, OwnerSnapshotObserver$onCommitAffectingLayout$1.INSTANCE$2, new Recomposer$performRecompose$1$1(placeableResult, 14, this));
        }
        MutableObjectFloatMap mutableObjectFloatMap7 = mutableObjectFloatMap2;
        Object[] objArr4 = mutableObjectFloatMap7.keys;
        long[] jArr5 = mutableObjectFloatMap7.metadata;
        int length2 = jArr5.length - 2;
        if (length2 >= 0) {
            int i25 = 0;
            while (true) {
                long j8 = jArr5[i25];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length2)) >>> 31);
                    long j9 = j8;
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j9 & 255) < 128) {
                            if (objArr4[(i25 << 3) + i27] != null) {
                                throw new ClassCastException();
                            }
                            if (mutableObjectFloatMap.findKeyIndex(null) < 0 && (parent = getParent()) != null) {
                                do {
                                    MutableObjectFloatMap mutableObjectFloatMap8 = parent.rulerValues;
                                    if (mutableObjectFloatMap8 != null && mutableObjectFloatMap8.findKeyIndex(null) >= 0) {
                                        break;
                                    } else {
                                        parent = parent.getParent();
                                    }
                                } while (parent != null);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i26 != 8) {
                        break;
                    }
                }
                if (i25 == length2) {
                    break;
                } else {
                    i25++;
                }
            }
        }
        mutableObjectFloatMap.clear();
    }

    @Override // androidx.compose.ui.layout.Placeable
    public final int get(HorizontalAlignmentLine horizontalAlignmentLine) {
        int calculateAlignmentLine;
        if (getHasMeasureResult() && (calculateAlignmentLine = calculateAlignmentLine(horizontalAlignmentLine)) != Integer.MIN_VALUE) {
            return calculateAlignmentLine + ((int) (this.apparentToRealOffset & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract LookaheadCapablePlaceable getChild();

    public abstract LayoutCoordinates getCoordinates();

    public abstract boolean getHasMeasureResult();

    public abstract LayoutNode getLayoutNode();

    public abstract MeasureResult getMeasureResult$ui_release();

    public abstract LookaheadCapablePlaceable getParent();

    /* renamed from: getPosition-nOcc-ac, reason: not valid java name */
    public abstract long mo450getPositionnOccac();

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
        return false;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult layout(final int i, final int i2, final Map map, final Function1 function1) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new MeasureResult() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1
                @Override // androidx.compose.ui.layout.MeasureResult
                public final Map getAlignmentLines() {
                    return map;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final int getHeight() {
                    return i2;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final Function1 getRulers() {
                    return null;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final int getWidth() {
                    return i;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final void placeChildren() {
                    function1.invoke(this.placementScope);
                }
            };
        }
        TsUtil.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    public abstract void replace$ui_release();

    @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
    public final void setPlacedUnderMotionFrameOfReference(boolean z) {
        this.isPlacedUnderMotionFrameOfReference = z;
    }
}
