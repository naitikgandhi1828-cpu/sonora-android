package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.activity.OnBackPressedDispatcher$addCallback$1;
import androidx.collection.MutableLongSet;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TailModifierNode;
import androidx.compose.ui.platform.AndroidComposeView$focusOwner$2;
import androidx.compose.ui.platform.AndroidComposeView$focusOwner$6;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import com.google.android.gms.tasks.zzr;
import com.sonora.player.ui.dsp.DSPHomeViewKt$GainCard$1$2$1;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class FocusOwnerImpl implements FocusOwner {
    public final FocusInvalidationManager focusInvalidationManager;
    public MutableLongSet keysCurrentlyDown;
    public final OnBackPressedDispatcher$addCallback$1 onClearFocusForOwner;
    public final OnBackPressedDispatcher$addCallback$1 onFocusRectInterop;
    public final AndroidComposeView$focusOwner$6 onLayoutDirection;
    public final DSPHomeViewKt$GainCard$1$2$1 onMoveFocusInterop;
    public final AndroidComposeView$focusOwner$2 onRequestFocusForOwner;
    public final FocusTargetNode rootFocusNode = new FocusTargetNode();
    public final zzr focusTransactionManager = new zzr(1);
    public final Modifier modifier = new FocusPropertiesElement(new FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0()).then(new ModifierNodeElement() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final Modifier.Node create() {
            return FocusOwnerImpl.this.rootFocusNode;
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return FocusOwnerImpl.this.rootFocusNode.hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void update(Modifier.Node node) {
        }
    });

    public FocusOwnerImpl(DSPHomeViewKt$GainCard$1$2$1 dSPHomeViewKt$GainCard$1$2$1, AndroidComposeView$focusOwner$2 androidComposeView$focusOwner$2, DSPHomeViewKt$GainCard$1$2$1 dSPHomeViewKt$GainCard$1$2$12, OnBackPressedDispatcher$addCallback$1 onBackPressedDispatcher$addCallback$1, OnBackPressedDispatcher$addCallback$1 onBackPressedDispatcher$addCallback$12, AndroidComposeView$focusOwner$6 androidComposeView$focusOwner$6) {
        this.onRequestFocusForOwner = androidComposeView$focusOwner$2;
        this.onMoveFocusInterop = dSPHomeViewKt$GainCard$1$2$12;
        this.onClearFocusForOwner = onBackPressedDispatcher$addCallback$1;
        this.onFocusRectInterop = onBackPressedDispatcher$addCallback$12;
        this.onLayoutDirection = androidComposeView$focusOwner$6;
        this.focusInvalidationManager = new FocusInvalidationManager(dSPHomeViewKt$GainCard$1$2$1, new OnBackPressedDispatcher$addCallback$1(0, this, FocusOwnerImpl.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 5));
    }

    /* renamed from: clearFocus-I7lrPNg, reason: not valid java name */
    public final boolean m256clearFocusI7lrPNg(int i, boolean z, boolean z2) {
        boolean clearFocus;
        int ordinal;
        zzr zzrVar = this.focusTransactionManager;
        FocusOwner$dispatchKeyEvent$1 focusOwner$dispatchKeyEvent$1 = FocusOwner$dispatchKeyEvent$1.INSTANCE$1;
        try {
            if (zzrVar.zzc) {
                zzr.access$cancelTransaction(zzrVar);
            }
            zzrVar.zzc = true;
            ((MutableVector) zzrVar.zzb).add(focusOwner$dispatchKeyEvent$1);
            FocusTargetNode focusTargetNode = this.rootFocusNode;
            if (!z && ((ordinal = Transition$$ExternalSyntheticOutline0.ordinal(FocusTraversalKt.m265performCustomClearFocusMxy_nc0(focusTargetNode, i))) == 1 || ordinal == 2 || ordinal == 3)) {
                clearFocus = false;
                if (clearFocus && z2) {
                    this.onClearFocusForOwner.invoke();
                }
                return clearFocus;
            }
            clearFocus = FocusTraversalKt.clearFocus(focusTargetNode, z, true);
            if (clearFocus) {
                this.onClearFocusForOwner.invoke();
            }
            return clearFocus;
        } finally {
            zzr.access$commitTransaction(zzrVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:370:0x00ab, code lost:
    
        if (((((~r10) << 6) & r10) & (-9187201950435737472L)) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x00ad, code lost:
    
        r2 = r6.findFirstAvailableSlot(r7);
        r8 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x00b5, code lost:
    
        if (r6.growthLimit != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x00c9, code lost:
    
        if (((r6.metadata[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x00d1, code lost:
    
        r2 = r6._capacity;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x00d5, code lost:
    
        if (r2 <= 8) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x00e5, code lost:
    
        if (java.lang.Long.compareUnsigned(r6._size * 32, r2 * 25) > 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x00e7, code lost:
    
        r2 = r6.metadata;
        r3 = r6._capacity;
        r10 = r6.elements;
        androidx.collection.ScatterMapKt.convertMetadataForCleanup(r2, r3);
        r11 = 0;
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x00f2, code lost:
    
        if (r11 == r3) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x00f4, code lost:
    
        r16 = r11 >> 3;
        r17 = (r11 & 7) << 3;
        r20 = (r2[r16] >> r17) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0105, code lost:
    
        if (r20 != r8) goto L450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0113, code lost:
    
        if (r20 == 254) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0118, code lost:
    
        r20 = java.lang.Long.hashCode(r10[r11]) * (-862048943);
        r14 = (r20 ^ (r20 << 16)) >>> 7;
        r21 = r6.findFirstAvailableSlot(r14);
        r14 = r14 & r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x039e, code lost:
    
        if (r6 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x013f, code lost:
    
        if ((((r21 - r14) & r3) / 8) != (((r11 - r14) & r3) / 8)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0141, code lost:
    
        r2[r16] = (r2[r16] & (~(255 << r17))) | ((r20 & 127) << r17);
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0164, code lost:
    
        r8 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0167, code lost:
    
        r0 = r21 >> 3;
        r8 = r2[r0];
        r1 = (r21 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0179, code lost:
    
        if (((r8 >> r1) & 255) != 128) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x017b, code lost:
    
        r35 = r4;
        r2[r0] = ((~(255 << r1)) & r8) | ((r20 & 127) << r1);
        r2[r16] = (r2[r16] & (~(255 << r17))) | (128 << r17);
        r10[r21] = r10[r11];
        r10[r11] = 0;
        r15 = r11;
        r37 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x01c8, code lost:
    
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r4 = r35;
        r12 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x01a0, code lost:
    
        r35 = r4;
        r37 = r12;
        r2[r0] = ((r20 & 127) << r1) | (r8 & (~(255 << r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x01b2, code lost:
    
        if (r15 != (-1)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x01b4, code lost:
    
        r15 = androidx.collection.ScatterMapKt.findEmptySlot(r2, r11 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x01ba, code lost:
    
        r10[r15] = r10[r21];
        r10[r21] = r10[r11];
        r10[r11] = r10[r15];
        r11 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0115, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0107, code lost:
    
        r15 = r11;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x01de, code lost:
    
        r35 = r4;
        r37 = r12;
        r6.growthLimit = androidx.collection.ScatterMapKt.loadedCapacity(r6._capacity) - r6._size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0263, code lost:
    
        r31 = r6.findFirstAvailableSlot(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x026c, code lost:
    
        r6._size++;
        r0 = r6.growthLimit;
        r1 = r6.metadata;
        r2 = r31 >> 3;
        r3 = r1[r2];
        r5 = (r31 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0287, code lost:
    
        if (((r3 >> r5) & 255) != 128) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0289, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x028c, code lost:
    
        r6.growthLimit = r0 - r7;
        r0 = r6._capacity;
        r3 = (r3 & (~(255 << r5))) | (r37 << r5);
        r1[r2] = r3;
        r1[(((r31 - 7) & r0) + (r0 & 7)) >> 3] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x028b, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x01ef, code lost:
    
        r35 = r4;
        r37 = r12;
        r0 = androidx.collection.ScatterMapKt.nextCapacity(r6._capacity);
        r1 = r6.metadata;
        r2 = r6.elements;
        r3 = r6._capacity;
        r6.initializeStorage(r0);
        r0 = r6.metadata;
        r4 = r6.elements;
        r5 = r6._capacity;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0209, code lost:
    
        if (r8 >= r3) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x021b, code lost:
    
        if (((r1[r8 >> 3] >> ((r8 & 7) << 3)) & 255) >= 128) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x021d, code lost:
    
        r9 = r2[r8];
        r11 = java.lang.Long.hashCode(r9) * (-862048943);
        r11 = r11 ^ (r11 << 16);
        r12 = r6.findFirstAvailableSlot(r11 >>> 7);
        r14 = r11 & 127;
        r11 = r12 >> 3;
        r13 = (r12 & 7) << 3;
        r21 = r1;
        r22 = r2;
        r1 = (r0[r11] & (~(255 << r13))) | (r14 << r13);
        r0[r11] = r1;
        r0[(((r12 - 7) & r5) + (r5 & 7)) >> 3] = r1;
        r4[r12] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x025c, code lost:
    
        r8 = r8 + 1;
        r1 = r21;
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0258, code lost:
    
        r21 = r1;
        r22 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x00cb, code lost:
    
        r35 = r4;
        r37 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x026a, code lost:
    
        r31 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x032f, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0331, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:220:0x064e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x04cb  */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v44, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v30, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* renamed from: dispatchKeyEvent-YhN2O0w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m257dispatchKeyEventYhN2O0w(KeyEvent keyEvent, Function0 function0) {
        FocusOwnerImpl focusOwnerImpl;
        int i;
        FocusTargetNode findActiveFocusNode;
        Modifier.Node node;
        DelegatingNode delegatingNode;
        Modifier.Node node2;
        NodeChain nodeChain;
        DelegatingNode delegatingNode2;
        NodeChain nodeChain2;
        KeyEvent keyEvent2;
        int size;
        NodeChain nodeChain3;
        long j;
        int i2;
        if (this.focusInvalidationManager.hasPendingInvalidation()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long m401getKeyZmokQxo = KeyEventType.m401getKeyZmokQxo(keyEvent);
        int m402getTypeZmokQxo = KeyEventType.m402getTypeZmokQxo(keyEvent);
        if (KeyEventType.m400equalsimpl0(m402getTypeZmokQxo, 2)) {
            MutableLongSet mutableLongSet = this.keysCurrentlyDown;
            if (mutableLongSet == null) {
                mutableLongSet = new MutableLongSet(3);
                this.keysCurrentlyDown = mutableLongSet;
            }
            MutableLongSet mutableLongSet2 = mutableLongSet;
            int hashCode = Long.hashCode(m401getKeyZmokQxo) * (-862048943);
            int i3 = hashCode ^ (hashCode << 16);
            int i4 = i3 >>> 7;
            int i5 = i3 & 127;
            int i6 = mutableLongSet2._capacity;
            int i7 = i4 & i6;
            int i8 = 0;
            loop0: while (true) {
                long[] jArr = mutableLongSet2.metadata;
                int i9 = i7 >> 3;
                int i10 = (i7 & 7) << 3;
                long j2 = (jArr[i9] >>> i10) | ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63));
                long j3 = i5;
                long j4 = j2 ^ (j3 * 72340172838076673L);
                long j5 = (j4 - 72340172838076673L) & (~j4) & (-9187201950435737472L);
                while (true) {
                    if (j5 == 0) {
                        break;
                    }
                    i2 = (i7 + (Long.numberOfTrailingZeros(j5) >> 3)) & i6;
                    if (mutableLongSet2.elements[i2] == m401getKeyZmokQxo) {
                        j = m401getKeyZmokQxo;
                        break loop0;
                    }
                    j5 &= j5 - 1;
                }
                i8 += 8;
                i7 = (i7 + i8) & i6;
            }
            mutableLongSet2.elements[i2] = j;
        } else if (KeyEventType.m400equalsimpl0(m402getTypeZmokQxo, 1)) {
            focusOwnerImpl = this;
            MutableLongSet mutableLongSet3 = focusOwnerImpl.keysCurrentlyDown;
            if (mutableLongSet3 == null || !mutableLongSet3.contains(m401getKeyZmokQxo)) {
                return false;
            }
            MutableLongSet mutableLongSet4 = focusOwnerImpl.keysCurrentlyDown;
            if (mutableLongSet4 != null) {
                int hashCode2 = Long.hashCode(m401getKeyZmokQxo) * (-862048943);
                int i11 = hashCode2 ^ (hashCode2 << 16);
                int i12 = i11 & 127;
                int i13 = mutableLongSet4._capacity;
                int i14 = (i11 >>> 7) & i13;
                int i15 = 0;
                loop23: while (true) {
                    long[] jArr2 = mutableLongSet4.metadata;
                    int i16 = i14 >> 3;
                    int i17 = (i14 & 7) << 3;
                    long j6 = ((jArr2[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr2[i16] >>> i17);
                    long j7 = (i12 * 72340172838076673L) ^ j6;
                    long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L);
                    while (true) {
                        if (j8 == 0) {
                            break;
                        }
                        i = ((Long.numberOfTrailingZeros(j8) >> 3) + i14) & i13;
                        if (mutableLongSet4.elements[i] == m401getKeyZmokQxo) {
                            break loop23;
                        }
                        j8 &= j8 - 1;
                    }
                    i15 += 8;
                    i14 = (i14 + i15) & i13;
                }
                if (i >= 0) {
                    mutableLongSet4._size--;
                    long[] jArr3 = mutableLongSet4.metadata;
                    int i18 = mutableLongSet4._capacity;
                    int i19 = i >> 3;
                    int i20 = (i & 7) << 3;
                    long j9 = (jArr3[i19] & (~(255 << i20))) | (254 << i20);
                    jArr3[i19] = j9;
                    jArr3[(((i - 7) & i18) + (i18 & 7)) >> 3] = j9;
                }
            }
            FocusTargetNode focusTargetNode = focusOwnerImpl.rootFocusNode;
            findActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusTargetNode);
            if (findActiveFocusNode != null) {
                Modifier.Node node3 = findActiveFocusNode.node;
                if (!node3.isAttached) {
                    TsUtil.throwIllegalStateException("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((node3.aggregateChildKindSet & 9216) != 0) {
                    node2 = null;
                    for (Modifier.Node node4 = node3.child; node4 != null; node4 = node4.child) {
                        int i21 = node4.kindSet;
                        if ((i21 & 9216) != 0) {
                            if ((i21 & 1024) != 0) {
                                break;
                            }
                            node2 = node4;
                        }
                    }
                } else {
                    node2 = null;
                }
            }
            if (findActiveFocusNode != null) {
                Modifier.Node node5 = findActiveFocusNode.node;
                if (!node5.isAttached) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                LayoutNode requireLayoutNode = Snake.requireLayoutNode(findActiveFocusNode);
                loop13: while (true) {
                    if (requireLayoutNode == null) {
                        delegatingNode2 = 0;
                        break;
                    }
                    if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 8192) != 0) {
                        while (node5 != null) {
                            if ((node5.kindSet & 8192) != 0) {
                                MutableVector mutableVector = null;
                                delegatingNode2 = node5;
                                while (delegatingNode2 != 0) {
                                    if (delegatingNode2 instanceof KeyInputModifierNode) {
                                        break loop13;
                                    }
                                    if ((delegatingNode2.kindSet & 8192) != 0 && (delegatingNode2 instanceof DelegatingNode)) {
                                        MutableVector mutableVector2 = mutableVector;
                                        Modifier.Node node6 = delegatingNode2;
                                        int i22 = 0;
                                        for (Modifier.Node node7 = delegatingNode2.delegate; node7 != null; node7 = node7.child) {
                                            if ((node7.kindSet & 8192) != 0) {
                                                i22++;
                                                if (i22 == 1) {
                                                    node6 = node7;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (node6 != null) {
                                                        mutableVector2.add(node6);
                                                        node6 = null;
                                                    }
                                                    mutableVector2.add(node7);
                                                }
                                            }
                                        }
                                        if (i22 == 1) {
                                            delegatingNode2 = node6;
                                            mutableVector = mutableVector2;
                                        } else {
                                            mutableVector = mutableVector2;
                                        }
                                    }
                                    delegatingNode2 = Snake.access$pop(mutableVector);
                                }
                            }
                            node5 = node5.parent;
                        }
                    }
                    requireLayoutNode = requireLayoutNode.getParent$ui_release();
                    node5 = (requireLayoutNode == null || (nodeChain2 = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain2.tail;
                }
                Object obj = (KeyInputModifierNode) delegatingNode2;
                if (obj != null) {
                    node2 = ((Modifier.Node) obj).node;
                    if (node2 != null) {
                        return false;
                    }
                    Modifier.Node node8 = node2.node;
                    if (!node8.isAttached) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    Modifier.Node node9 = node8.parent;
                    LayoutNode requireLayoutNode2 = Snake.requireLayoutNode(node2);
                    ArrayList arrayList = null;
                    while (requireLayoutNode2 != null) {
                        if ((((Modifier.Node) requireLayoutNode2.nodes.head).aggregateChildKindSet & 8192) != 0) {
                            while (node9 != null) {
                                if ((node9.kindSet & 8192) != 0) {
                                    Modifier.Node node10 = node9;
                                    MutableVector mutableVector3 = null;
                                    while (node10 != null) {
                                        if (node10 instanceof KeyInputModifierNode) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(node10);
                                        } else if ((node10.kindSet & 8192) != 0 && (node10 instanceof DelegatingNode)) {
                                            MutableVector mutableVector4 = mutableVector3;
                                            Modifier.Node node11 = node10;
                                            int i23 = 0;
                                            for (Modifier.Node node12 = ((DelegatingNode) node10).delegate; node12 != null; node12 = node12.child) {
                                                if ((node12.kindSet & 8192) != 0) {
                                                    i23++;
                                                    if (i23 == 1) {
                                                        node11 = node12;
                                                    } else {
                                                        if (mutableVector4 == null) {
                                                            mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (node11 != null) {
                                                            mutableVector4.add(node11);
                                                            node11 = null;
                                                        }
                                                        mutableVector4.add(node12);
                                                    }
                                                }
                                            }
                                            if (i23 == 1) {
                                                node10 = node11;
                                                mutableVector3 = mutableVector4;
                                            } else {
                                                mutableVector3 = mutableVector4;
                                            }
                                        }
                                        node10 = Snake.access$pop(mutableVector3);
                                    }
                                }
                                node9 = node9.parent;
                            }
                        }
                        requireLayoutNode2 = requireLayoutNode2.getParent$ui_release();
                        node9 = (requireLayoutNode2 == null || (nodeChain3 = requireLayoutNode2.nodes) == null) ? null : (TailModifierNode) nodeChain3.tail;
                    }
                    if (arrayList == null || arrayList.size() - 1 < 0) {
                        keyEvent2 = keyEvent;
                    } else {
                        while (true) {
                            int i24 = size - 1;
                            keyEvent2 = keyEvent;
                            if (((KeyInputModifierNode) arrayList.get(size)).mo22onPreKeyEventZmokQxo(keyEvent2)) {
                                return true;
                            }
                            if (i24 < 0) {
                                break;
                            }
                            size = i24;
                        }
                    }
                    DelegatingNode delegatingNode3 = node2.node;
                    MutableVector mutableVector5 = null;
                    while (delegatingNode3 != 0) {
                        if (delegatingNode3 instanceof KeyInputModifierNode) {
                            if (((KeyInputModifierNode) delegatingNode3).mo22onPreKeyEventZmokQxo(keyEvent2)) {
                                return true;
                            }
                        } else if ((delegatingNode3.kindSet & 8192) != 0 && (delegatingNode3 instanceof DelegatingNode)) {
                            Modifier.Node node13 = delegatingNode3.delegate;
                            ?? r7 = mutableVector5;
                            int i25 = 0;
                            delegatingNode3 = delegatingNode3;
                            while (node13 != null) {
                                if ((node13.kindSet & 8192) != 0) {
                                    i25++;
                                    r7 = r7;
                                    if (i25 == 1) {
                                        delegatingNode3 = node13;
                                    } else {
                                        if (r7 == 0) {
                                            r7 = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (delegatingNode3 != 0) {
                                            r7.add(delegatingNode3);
                                            delegatingNode3 = 0;
                                        }
                                        r7.add(node13);
                                    }
                                }
                                node13 = node13.child;
                                delegatingNode3 = delegatingNode3;
                                r7 = r7;
                            }
                            if (i25 == 1) {
                                mutableVector5 = r7;
                            } else {
                                mutableVector5 = r7;
                            }
                        }
                        delegatingNode3 = Snake.access$pop(mutableVector5);
                    }
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        return true;
                    }
                    boolean z = true;
                    DelegatingNode delegatingNode4 = node2.node;
                    MutableVector mutableVector6 = null;
                    while (delegatingNode4 != 0) {
                        if (delegatingNode4 instanceof KeyInputModifierNode) {
                            if (((KeyInputModifierNode) delegatingNode4).mo20onKeyEventZmokQxo(keyEvent2)) {
                                return z;
                            }
                        } else if ((delegatingNode4.kindSet & 8192) != 0 && (delegatingNode4 instanceof DelegatingNode)) {
                            MutableVector mutableVector7 = mutableVector6;
                            Modifier.Node node14 = delegatingNode4;
                            int i26 = 0;
                            for (Modifier.Node node15 = delegatingNode4.delegate; node15 != null; node15 = node15.child) {
                                if ((node15.kindSet & 8192) != 0) {
                                    i26++;
                                    if (i26 == 1) {
                                        node14 = node15;
                                    } else {
                                        if (mutableVector7 == null) {
                                            mutableVector7 = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (node14 != null) {
                                            mutableVector7.add(node14);
                                            node14 = null;
                                        }
                                        mutableVector7.add(node15);
                                    }
                                }
                            }
                            z = true;
                            if (i26 == 1) {
                                delegatingNode4 = node14;
                                mutableVector6 = mutableVector7;
                            } else {
                                mutableVector6 = mutableVector7;
                            }
                        }
                        delegatingNode4 = Snake.access$pop(mutableVector6);
                        z = true;
                    }
                    if (arrayList == null) {
                        return false;
                    }
                    int size2 = arrayList.size();
                    for (int i27 = 0; i27 < size2; i27++) {
                        if (((KeyInputModifierNode) arrayList.get(i27)).mo20onKeyEventZmokQxo(keyEvent2)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            node = focusTargetNode.node;
            if (node.isAttached) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node16 = node.parent;
            LayoutNode requireLayoutNode3 = Snake.requireLayoutNode(focusTargetNode);
            loop17: while (true) {
                if (requireLayoutNode3 == null) {
                    delegatingNode = 0;
                    break;
                }
                if ((((Modifier.Node) requireLayoutNode3.nodes.head).aggregateChildKindSet & 8192) != 0) {
                    while (node16 != null) {
                        if ((node16.kindSet & 8192) != 0) {
                            delegatingNode = node16;
                            MutableVector mutableVector8 = null;
                            while (delegatingNode != 0) {
                                if (delegatingNode instanceof KeyInputModifierNode) {
                                    break loop17;
                                }
                                if ((delegatingNode.kindSet & 8192) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                    MutableVector mutableVector9 = mutableVector8;
                                    Modifier.Node node17 = delegatingNode;
                                    int i28 = 0;
                                    for (Modifier.Node node18 = delegatingNode.delegate; node18 != null; node18 = node18.child) {
                                        if ((node18.kindSet & 8192) != 0) {
                                            i28++;
                                            if (i28 == 1) {
                                                node17 = node18;
                                            } else {
                                                if (mutableVector9 == null) {
                                                    mutableVector9 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node17 != null) {
                                                    mutableVector9.add(node17);
                                                    node17 = null;
                                                }
                                                mutableVector9.add(node18);
                                            }
                                        }
                                    }
                                    if (i28 == 1) {
                                        delegatingNode = node17;
                                        mutableVector8 = mutableVector9;
                                    } else {
                                        mutableVector8 = mutableVector9;
                                    }
                                }
                                delegatingNode = Snake.access$pop(mutableVector8);
                            }
                        }
                        node16 = node16.parent;
                    }
                }
                requireLayoutNode3 = requireLayoutNode3.getParent$ui_release();
                node16 = (requireLayoutNode3 == null || (nodeChain = requireLayoutNode3.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
            }
            Object obj2 = (KeyInputModifierNode) delegatingNode;
            node2 = obj2 != null ? ((Modifier.Node) obj2).node : null;
            if (node2 != null) {
            }
        }
        focusOwnerImpl = this;
        FocusTargetNode focusTargetNode2 = focusOwnerImpl.rootFocusNode;
        findActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusTargetNode2);
        if (findActiveFocusNode != null) {
        }
        if (findActiveFocusNode != null) {
        }
        node = focusTargetNode2.node;
        if (node.isAttached) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.runtime.collection.MutableVector] */
    /* renamed from: focusSearch-ULY8qGw, reason: not valid java name */
    public final Boolean m258focusSearchULY8qGw(int i, Rect rect, Function1 function1) {
        FocusTargetNode focusTargetNode;
        FocusTargetNode focusTargetNode2;
        NodeChain nodeChain;
        boolean backwardFocusSearch;
        FocusRequester focusRequester;
        FocusRequester focusRequester2;
        FocusTargetNode focusTargetNode3 = this.rootFocusNode;
        FocusTargetNode findActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusTargetNode3);
        AndroidComposeView$focusOwner$6 androidComposeView$focusOwner$6 = this.onLayoutDirection;
        int i2 = 4;
        if (findActiveFocusNode != null) {
            LayoutDirection layoutDirection = (LayoutDirection) androidComposeView$focusOwner$6.get();
            FocusPropertiesImpl fetchFocusProperties$ui_release = findActiveFocusNode.fetchFocusProperties$ui_release();
            if (FocusDirection.m254equalsimpl0(i, 1)) {
                focusRequester = fetchFocusProperties$ui_release.next;
            } else if (FocusDirection.m254equalsimpl0(i, 2)) {
                focusRequester = fetchFocusProperties$ui_release.previous;
            } else if (FocusDirection.m254equalsimpl0(i, 5)) {
                focusRequester = fetchFocusProperties$ui_release.up;
            } else if (FocusDirection.m254equalsimpl0(i, 6)) {
                focusRequester = fetchFocusProperties$ui_release.down;
            } else if (FocusDirection.m254equalsimpl0(i, 3)) {
                int ordinal = layoutDirection.ordinal();
                if (ordinal == 0) {
                    focusRequester2 = fetchFocusProperties$ui_release.start;
                } else {
                    if (ordinal != 1) {
                        throw new HttpException();
                    }
                    focusRequester2 = fetchFocusProperties$ui_release.end;
                }
                if (focusRequester2 == FocusRequester.Default) {
                    focusRequester2 = null;
                }
                if (focusRequester2 == null) {
                    focusRequester = fetchFocusProperties$ui_release.left;
                }
                focusRequester = focusRequester2;
            } else if (FocusDirection.m254equalsimpl0(i, 4)) {
                int ordinal2 = layoutDirection.ordinal();
                if (ordinal2 == 0) {
                    focusRequester2 = fetchFocusProperties$ui_release.end;
                } else {
                    if (ordinal2 != 1) {
                        throw new HttpException();
                    }
                    focusRequester2 = fetchFocusProperties$ui_release.start;
                }
                if (focusRequester2 == FocusRequester.Default) {
                    focusRequester2 = null;
                }
                if (focusRequester2 == null) {
                    focusRequester = fetchFocusProperties$ui_release.right;
                }
                focusRequester = focusRequester2;
            } else if (FocusDirection.m254equalsimpl0(i, 7)) {
                fetchFocusProperties$ui_release.enter.getClass();
                focusRequester = FocusRequester.Default;
            } else {
                if (!FocusDirection.m254equalsimpl0(i, 8)) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                fetchFocusProperties$ui_release.exit.getClass();
                focusRequester = FocusRequester.Default;
            }
            if (Intrinsics.areEqual(focusRequester, FocusRequester.Cancel)) {
                return null;
            }
            focusTargetNode = null;
            if (!Intrinsics.areEqual(focusRequester, FocusRequester.Default)) {
                return Boolean.valueOf(focusRequester.findFocusTargetNode$ui_release(function1));
            }
        } else {
            focusTargetNode = null;
            findActiveFocusNode = null;
        }
        LayoutDirection layoutDirection2 = (LayoutDirection) androidComposeView$focusOwner$6.get();
        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(findActiveFocusNode, this, function1);
        if (FocusDirection.m254equalsimpl0(i, 1) ? true : FocusDirection.m254equalsimpl0(i, 2)) {
            if (FocusDirection.m254equalsimpl0(i, 1)) {
                backwardFocusSearch = FocusTraversalKt.forwardFocusSearch(focusTargetNode3, appBarKt$settleAppBar$2);
            } else {
                if (!FocusDirection.m254equalsimpl0(i, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                backwardFocusSearch = FocusTraversalKt.backwardFocusSearch(focusTargetNode3, appBarKt$settleAppBar$2);
            }
            return Boolean.valueOf(backwardFocusSearch);
        }
        if (FocusDirection.m254equalsimpl0(i, 3) ? true : FocusDirection.m254equalsimpl0(i, 4) ? true : FocusDirection.m254equalsimpl0(i, 5) ? true : FocusDirection.m254equalsimpl0(i, 6)) {
            return FocusTraversalKt.m273twoDimensionalFocusSearchsMXa3k8(i, appBarKt$settleAppBar$2, focusTargetNode3, rect);
        }
        if (FocusDirection.m254equalsimpl0(i, 7)) {
            int ordinal3 = layoutDirection2.ordinal();
            if (ordinal3 != 0) {
                if (ordinal3 != 1) {
                    throw new HttpException();
                }
                i2 = 3;
            }
            FocusTargetNode findActiveFocusNode2 = FocusTraversalKt.findActiveFocusNode(focusTargetNode3);
            return findActiveFocusNode2 != null ? FocusTraversalKt.m273twoDimensionalFocusSearchsMXa3k8(i2, appBarKt$settleAppBar$2, findActiveFocusNode2, rect) : focusTargetNode;
        }
        if (!FocusDirection.m254equalsimpl0(i, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) FocusDirection.m255toStringimpl(i))).toString());
        }
        FocusTargetNode findActiveFocusNode3 = FocusTraversalKt.findActiveFocusNode(focusTargetNode3);
        boolean z = false;
        if (findActiveFocusNode3 != null) {
            Modifier.Node node = findActiveFocusNode3.node;
            if (!node.isAttached) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node2 = node.parent;
            LayoutNode requireLayoutNode = Snake.requireLayoutNode(findActiveFocusNode3);
            loop0: while (requireLayoutNode != null) {
                if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 1024) != 0) {
                    while (node2 != null) {
                        if ((node2.kindSet & 1024) != 0) {
                            Modifier.Node node3 = node2;
                            ?? r5 = focusTargetNode;
                            while (node3 != null) {
                                if (node3 instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode4 = (FocusTargetNode) node3;
                                    if (focusTargetNode4.fetchFocusProperties$ui_release().canFocus) {
                                        focusTargetNode2 = focusTargetNode4;
                                        break loop0;
                                    }
                                } else if ((node3.kindSet & 1024) != 0 && (node3 instanceof DelegatingNode)) {
                                    Modifier.Node node4 = ((DelegatingNode) node3).delegate;
                                    int i3 = 0;
                                    r5 = r5;
                                    while (node4 != null) {
                                        if ((node4.kindSet & 1024) != 0) {
                                            i3++;
                                            r5 = r5;
                                            if (i3 == 1) {
                                                node3 = node4;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node3 != null) {
                                                    r5.add(node3);
                                                    node3 = focusTargetNode;
                                                }
                                                r5.add(node4);
                                            }
                                        }
                                        node4 = node4.child;
                                        r5 = r5;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                node3 = Snake.access$pop(r5);
                            }
                        }
                        node2 = node2.parent;
                    }
                }
                requireLayoutNode = requireLayoutNode.getParent$ui_release();
                node2 = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? focusTargetNode : (TailModifierNode) nodeChain.tail;
            }
        }
        focusTargetNode2 = focusTargetNode;
        if (focusTargetNode2 != null && !focusTargetNode2.equals(focusTargetNode3)) {
            z = ((Boolean) appBarKt$settleAppBar$2.invoke(focusTargetNode2)).booleanValue();
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: moveFocus-3ESFkO8, reason: not valid java name */
    public final boolean m259moveFocus3ESFkO8(int i) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = Boolean.FALSE;
        Boolean m258focusSearchULY8qGw = m258focusSearchULY8qGw(i, (Rect) this.onFocusRectInterop.invoke(), new SnapshotStateList$addAll$1(i, 3, ref$ObjectRef));
        if (m258focusSearchULY8qGw == null || ref$ObjectRef.element == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (m258focusSearchULY8qGw.equals(bool) && Intrinsics.areEqual(ref$ObjectRef.element, bool)) {
            return true;
        }
        if (!(FocusDirection.m254equalsimpl0(i, 1) ? true : FocusDirection.m254equalsimpl0(i, 2))) {
            return ((Boolean) this.onMoveFocusInterop.invoke(new FocusDirection(i))).booleanValue();
        }
        if (!m256clearFocusI7lrPNg(i, false, false)) {
            return false;
        }
        Boolean m258focusSearchULY8qGw2 = m258focusSearchULY8qGw(i, null, new FocusOwnerImpl$takeFocus$1(i, 0));
        return m258focusSearchULY8qGw2 != null ? m258focusSearchULY8qGw2.booleanValue() : false;
    }
}
