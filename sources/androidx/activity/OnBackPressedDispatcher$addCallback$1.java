package androidx.activity;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.collection.MutableScatterSet;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusInvalidationManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims$Api29Impl;
import androidx.compose.ui.platform.coreshims.ViewCompatShims$Api30Impl;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class OnBackPressedDispatcher$addCallback$1 extends FunctionReferenceImpl implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OnBackPressedDispatcher$addCallback$1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.$r8$classId = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FocusInvalidationManager focusInvalidationManager;
        MutableScatterSet mutableScatterSet;
        MutableScatterSet mutableScatterSet2;
        Object[] objArr;
        long[] jArr;
        FocusInvalidationManager focusInvalidationManager2;
        MutableScatterSet mutableScatterSet3;
        MutableScatterSet mutableScatterSet4;
        Object[] objArr2;
        long[] jArr2;
        MutableVector mutableVector;
        MutableVector mutableVector2;
        FocusInvalidationManager focusInvalidationManager3;
        MutableScatterSet mutableScatterSet5;
        MutableScatterSet mutableScatterSet6;
        MutableScatterSet mutableScatterSet7;
        int i;
        MutableVector mutableVector3;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        int i2;
        MutableVector mutableVector4;
        MutableVector mutableVector5;
        Object[] objArr5;
        long[] jArr5;
        int i3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((OnBackPressedDispatcher) this.receiver).updateEnabledCallbacks();
                return Unit.INSTANCE;
            case 1:
                ((OnBackPressedDispatcher) this.receiver).updateEnabledCallbacks();
                return Unit.INSTANCE;
            case 2:
                SelectionManager selectionManager = (SelectionManager) this.receiver;
                selectionManager.copy$foundation_release();
                selectionManager.onRelease();
                return Unit.INSTANCE;
            case 3:
                ((SelectionManager) this.receiver).selectAll$foundation_release();
                return Unit.INSTANCE;
            case 4:
                FocusInvalidationManager focusInvalidationManager4 = (FocusInvalidationManager) this.receiver;
                MutableScatterSet mutableScatterSet8 = focusInvalidationManager4.focusPropertiesNodes;
                Object[] objArr6 = mutableScatterSet8.elements;
                long[] jArr6 = mutableScatterSet8.metadata;
                int length = jArr6.length - 2;
                char c = 7;
                long j = -9187201950435737472L;
                MutableScatterSet mutableScatterSet9 = focusInvalidationManager4.focusTargetNodes;
                int i4 = 8;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j2 = jArr6[i5];
                        if ((((~j2) << c) & j2 & j) != j) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j2 & 255) < 128) {
                                    Modifier.Node node = (Modifier.Node) ((FocusPropertiesModifierNode) objArr6[(i5 << 3) + i7]);
                                    Modifier.Node node2 = node.node;
                                    if (node2.isAttached) {
                                        MutableVector mutableVector6 = null;
                                        while (node2 != null) {
                                            if (node2 instanceof FocusTargetNode) {
                                                mutableScatterSet9.add((FocusTargetNode) node2);
                                            } else if ((node2.kindSet & 1024) != 0 && (node2 instanceof DelegatingNode)) {
                                                Modifier.Node node3 = ((DelegatingNode) node2).delegate;
                                                objArr5 = objArr6;
                                                int i8 = 0;
                                                while (node3 != null) {
                                                    long[] jArr7 = jArr6;
                                                    if ((node3.kindSet & 1024) != 0) {
                                                        i8++;
                                                        if (i8 == 1) {
                                                            node2 = node3;
                                                        } else {
                                                            if (mutableVector6 == null) {
                                                                i3 = i8;
                                                                mutableVector6 = new MutableVector(new Modifier.Node[16]);
                                                            } else {
                                                                i3 = i8;
                                                            }
                                                            if (node2 != null) {
                                                                mutableVector6.add(node2);
                                                                node2 = null;
                                                            }
                                                            mutableVector6.add(node3);
                                                            i8 = i3;
                                                        }
                                                    }
                                                    node3 = node3.child;
                                                    jArr6 = jArr7;
                                                }
                                                jArr5 = jArr6;
                                                if (i8 == 1) {
                                                    objArr6 = objArr5;
                                                    jArr6 = jArr5;
                                                }
                                                node2 = Snake.access$pop(mutableVector6);
                                                objArr6 = objArr5;
                                                jArr6 = jArr5;
                                            }
                                            objArr5 = objArr6;
                                            jArr5 = jArr6;
                                            node2 = Snake.access$pop(mutableVector6);
                                            objArr6 = objArr5;
                                            jArr6 = jArr5;
                                        }
                                        objArr4 = objArr6;
                                        jArr4 = jArr6;
                                        Modifier.Node node4 = node.node;
                                        if (!node4.isAttached) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        MutableVector mutableVector7 = new MutableVector(new Modifier.Node[16]);
                                        Modifier.Node node5 = node4.child;
                                        if (node5 == null) {
                                            Snake.access$addLayoutNodeChildren(mutableVector7, node4);
                                        } else {
                                            mutableVector7.add(node5);
                                        }
                                        while (mutableVector7.isNotEmpty()) {
                                            Modifier.Node node6 = (Modifier.Node) mutableVector7.removeAt(mutableVector7.size - 1);
                                            if ((node6.aggregateChildKindSet & 1024) == 0) {
                                                Snake.access$addLayoutNodeChildren(mutableVector7, node6);
                                            } else {
                                                while (true) {
                                                    if (node6 == null) {
                                                        break;
                                                    }
                                                    if ((node6.kindSet & 1024) != 0) {
                                                        MutableVector mutableVector8 = null;
                                                        while (node6 != null) {
                                                            if (node6 instanceof FocusTargetNode) {
                                                                mutableScatterSet9.add((FocusTargetNode) node6);
                                                            } else if ((node6.kindSet & 1024) != 0 && (node6 instanceof DelegatingNode)) {
                                                                Modifier.Node node7 = ((DelegatingNode) node6).delegate;
                                                                int i9 = 0;
                                                                while (node7 != null) {
                                                                    if ((node7.kindSet & 1024) != 0) {
                                                                        i9++;
                                                                        if (i9 == 1) {
                                                                            mutableVector5 = mutableVector7;
                                                                            node6 = node7;
                                                                        } else {
                                                                            if (mutableVector8 == null) {
                                                                                mutableVector5 = mutableVector7;
                                                                                mutableVector8 = new MutableVector(new Modifier.Node[16]);
                                                                            } else {
                                                                                mutableVector5 = mutableVector7;
                                                                            }
                                                                            if (node6 != null) {
                                                                                mutableVector8.add(node6);
                                                                                node6 = null;
                                                                            }
                                                                            mutableVector8.add(node7);
                                                                        }
                                                                    } else {
                                                                        mutableVector5 = mutableVector7;
                                                                    }
                                                                    node7 = node7.child;
                                                                    mutableVector7 = mutableVector5;
                                                                }
                                                                mutableVector4 = mutableVector7;
                                                                if (i9 == 1) {
                                                                    mutableVector7 = mutableVector4;
                                                                }
                                                                node6 = Snake.access$pop(mutableVector8);
                                                                mutableVector7 = mutableVector4;
                                                            }
                                                            mutableVector4 = mutableVector7;
                                                            node6 = Snake.access$pop(mutableVector8);
                                                            mutableVector7 = mutableVector4;
                                                        }
                                                    } else {
                                                        node6 = node6.child;
                                                        mutableVector7 = mutableVector7;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        objArr4 = objArr6;
                                        jArr4 = jArr6;
                                    }
                                    i2 = 8;
                                } else {
                                    objArr4 = objArr6;
                                    jArr4 = jArr6;
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i7++;
                                i4 = i2;
                                objArr6 = objArr4;
                                jArr6 = jArr4;
                            }
                            objArr3 = objArr6;
                            jArr3 = jArr6;
                            if (i6 != i4) {
                            }
                        } else {
                            objArr3 = objArr6;
                            jArr3 = jArr6;
                        }
                        if (i5 != length) {
                            i5++;
                            objArr6 = objArr3;
                            jArr6 = jArr3;
                            c = 7;
                            i4 = 8;
                            j = -9187201950435737472L;
                        }
                    }
                }
                mutableScatterSet8.clear();
                MutableScatterSet mutableScatterSet10 = focusInvalidationManager4.focusEventNodes;
                Object[] objArr7 = mutableScatterSet10.elements;
                long[] jArr8 = mutableScatterSet10.metadata;
                int length2 = jArr8.length - 2;
                MutableScatterSet mutableScatterSet11 = focusInvalidationManager4.focusTargetsWithInvalidatedFocusEvents;
                if (length2 >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j3 = jArr8[i10];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j3 & 255) < 128) {
                                    FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) objArr7[(i10 << 3) + i12];
                                    Modifier.Node node8 = (Modifier.Node) focusEventModifierNode;
                                    objArr2 = objArr7;
                                    Modifier.Node node9 = node8.node;
                                    jArr2 = jArr8;
                                    boolean z = node9.isAttached;
                                    FocusStateImpl focusStateImpl = FocusStateImpl.Inactive;
                                    if (z) {
                                        boolean z2 = false;
                                        Modifier.Node node10 = node9;
                                        boolean z3 = true;
                                        FocusTargetNode focusTargetNode = null;
                                        MutableVector mutableVector9 = null;
                                        while (node10 != null) {
                                            FocusStateImpl focusStateImpl2 = focusStateImpl;
                                            if (node10 instanceof FocusTargetNode) {
                                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) node10;
                                                if (focusTargetNode != null) {
                                                    z2 = true;
                                                }
                                                if (mutableScatterSet9.contains(focusTargetNode2)) {
                                                    mutableScatterSet11.add(focusTargetNode2);
                                                    z3 = false;
                                                }
                                                focusInvalidationManager3 = focusInvalidationManager4;
                                                mutableScatterSet5 = mutableScatterSet8;
                                                mutableScatterSet6 = mutableScatterSet10;
                                                focusTargetNode = focusTargetNode2;
                                            } else if ((node10.kindSet & 1024) == 0 || !(node10 instanceof DelegatingNode)) {
                                                focusInvalidationManager3 = focusInvalidationManager4;
                                                mutableScatterSet5 = mutableScatterSet8;
                                                mutableScatterSet6 = mutableScatterSet10;
                                            } else {
                                                Modifier.Node node11 = ((DelegatingNode) node10).delegate;
                                                mutableScatterSet5 = mutableScatterSet8;
                                                int i13 = 0;
                                                while (node11 != null) {
                                                    FocusInvalidationManager focusInvalidationManager5 = focusInvalidationManager4;
                                                    if ((node11.kindSet & 1024) != 0) {
                                                        i13++;
                                                        if (i13 == 1) {
                                                            mutableScatterSet7 = mutableScatterSet10;
                                                            node10 = node11;
                                                        } else {
                                                            if (mutableVector9 == null) {
                                                                i = i13;
                                                                mutableScatterSet7 = mutableScatterSet10;
                                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                                            } else {
                                                                i = i13;
                                                                mutableScatterSet7 = mutableScatterSet10;
                                                                mutableVector3 = mutableVector9;
                                                            }
                                                            if (node10 != null) {
                                                                mutableVector3.add(node10);
                                                                node10 = null;
                                                            }
                                                            mutableVector3.add(node11);
                                                            mutableVector9 = mutableVector3;
                                                            i13 = i;
                                                        }
                                                    } else {
                                                        mutableScatterSet7 = mutableScatterSet10;
                                                    }
                                                    node11 = node11.child;
                                                    focusInvalidationManager4 = focusInvalidationManager5;
                                                    mutableScatterSet10 = mutableScatterSet7;
                                                }
                                                focusInvalidationManager3 = focusInvalidationManager4;
                                                mutableScatterSet6 = mutableScatterSet10;
                                                if (i13 == 1) {
                                                    focusStateImpl = focusStateImpl2;
                                                    mutableScatterSet8 = mutableScatterSet5;
                                                    focusInvalidationManager4 = focusInvalidationManager3;
                                                    mutableScatterSet10 = mutableScatterSet6;
                                                }
                                            }
                                            node10 = Snake.access$pop(mutableVector9);
                                            focusStateImpl = focusStateImpl2;
                                            mutableScatterSet8 = mutableScatterSet5;
                                            focusInvalidationManager4 = focusInvalidationManager3;
                                            mutableScatterSet10 = mutableScatterSet6;
                                        }
                                        focusInvalidationManager2 = focusInvalidationManager4;
                                        mutableScatterSet3 = mutableScatterSet8;
                                        mutableScatterSet4 = mutableScatterSet10;
                                        FocusStateImpl focusStateImpl3 = focusStateImpl;
                                        Modifier.Node node12 = node8.node;
                                        if (!node12.isAttached) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        MutableVector mutableVector10 = new MutableVector(new Modifier.Node[16]);
                                        Modifier.Node node13 = node12.child;
                                        if (node13 == null) {
                                            Snake.access$addLayoutNodeChildren(mutableVector10, node12);
                                        } else {
                                            mutableVector10.add(node13);
                                        }
                                        while (mutableVector10.isNotEmpty()) {
                                            Modifier.Node node14 = (Modifier.Node) mutableVector10.removeAt(mutableVector10.size - 1);
                                            if ((node14.aggregateChildKindSet & 1024) == 0) {
                                                Snake.access$addLayoutNodeChildren(mutableVector10, node14);
                                            } else {
                                                while (node14 != null) {
                                                    if ((node14.kindSet & 1024) != 0) {
                                                        MutableVector mutableVector11 = null;
                                                        while (node14 != null) {
                                                            if (node14 instanceof FocusTargetNode) {
                                                                FocusTargetNode focusTargetNode3 = (FocusTargetNode) node14;
                                                                if (focusTargetNode != null) {
                                                                    z2 = true;
                                                                }
                                                                if (mutableScatterSet9.contains(focusTargetNode3)) {
                                                                    mutableScatterSet11.add(focusTargetNode3);
                                                                    z3 = false;
                                                                }
                                                                focusTargetNode = focusTargetNode3;
                                                            } else if ((node14.kindSet & 1024) != 0 && (node14 instanceof DelegatingNode)) {
                                                                Modifier.Node node15 = ((DelegatingNode) node14).delegate;
                                                                int i14 = 0;
                                                                while (node15 != null) {
                                                                    if ((node15.kindSet & 1024) != 0) {
                                                                        i14++;
                                                                        if (i14 == 1) {
                                                                            mutableVector2 = mutableVector10;
                                                                            node14 = node15;
                                                                        } else {
                                                                            if (mutableVector11 == null) {
                                                                                mutableVector2 = mutableVector10;
                                                                                mutableVector11 = new MutableVector(new Modifier.Node[16]);
                                                                            } else {
                                                                                mutableVector2 = mutableVector10;
                                                                            }
                                                                            if (node14 != null) {
                                                                                mutableVector11.add(node14);
                                                                                node14 = null;
                                                                            }
                                                                            mutableVector11.add(node15);
                                                                            node15 = node15.child;
                                                                            mutableVector10 = mutableVector2;
                                                                        }
                                                                    } else {
                                                                        mutableVector2 = mutableVector10;
                                                                    }
                                                                    node15 = node15.child;
                                                                    mutableVector10 = mutableVector2;
                                                                }
                                                                mutableVector = mutableVector10;
                                                                if (i14 == 1) {
                                                                    mutableVector10 = mutableVector;
                                                                }
                                                                node14 = Snake.access$pop(mutableVector11);
                                                                mutableVector10 = mutableVector;
                                                            }
                                                            mutableVector = mutableVector10;
                                                            node14 = Snake.access$pop(mutableVector11);
                                                            mutableVector10 = mutableVector;
                                                        }
                                                    } else {
                                                        node14 = node14.child;
                                                        mutableVector10 = mutableVector10;
                                                    }
                                                }
                                            }
                                            mutableVector10 = mutableVector10;
                                        }
                                        if (z3) {
                                            focusEventModifierNode.onFocusEvent(z2 ? FocusTraversalKt.getFocusState(focusEventModifierNode) : focusTargetNode != null ? focusTargetNode.getFocusState() : focusStateImpl3);
                                        }
                                        j3 >>= 8;
                                        i12++;
                                        objArr7 = objArr2;
                                        jArr8 = jArr2;
                                        mutableScatterSet8 = mutableScatterSet3;
                                        focusInvalidationManager4 = focusInvalidationManager2;
                                        mutableScatterSet10 = mutableScatterSet4;
                                    } else {
                                        focusEventModifierNode.onFocusEvent(focusStateImpl);
                                        focusInvalidationManager2 = focusInvalidationManager4;
                                        mutableScatterSet3 = mutableScatterSet8;
                                        mutableScatterSet4 = mutableScatterSet10;
                                    }
                                } else {
                                    focusInvalidationManager2 = focusInvalidationManager4;
                                    mutableScatterSet3 = mutableScatterSet8;
                                    mutableScatterSet4 = mutableScatterSet10;
                                    objArr2 = objArr7;
                                    jArr2 = jArr8;
                                }
                                j3 >>= 8;
                                i12++;
                                objArr7 = objArr2;
                                jArr8 = jArr2;
                                mutableScatterSet8 = mutableScatterSet3;
                                focusInvalidationManager4 = focusInvalidationManager2;
                                mutableScatterSet10 = mutableScatterSet4;
                            }
                            focusInvalidationManager = focusInvalidationManager4;
                            mutableScatterSet = mutableScatterSet8;
                            mutableScatterSet2 = mutableScatterSet10;
                            objArr = objArr7;
                            jArr = jArr8;
                            if (i11 != 8) {
                            }
                        } else {
                            focusInvalidationManager = focusInvalidationManager4;
                            mutableScatterSet = mutableScatterSet8;
                            mutableScatterSet2 = mutableScatterSet10;
                            objArr = objArr7;
                            jArr = jArr8;
                        }
                        if (i10 != length2) {
                            i10++;
                            objArr7 = objArr;
                            jArr8 = jArr;
                            mutableScatterSet8 = mutableScatterSet;
                            focusInvalidationManager4 = focusInvalidationManager;
                            mutableScatterSet10 = mutableScatterSet2;
                        }
                    }
                } else {
                    focusInvalidationManager = focusInvalidationManager4;
                    mutableScatterSet = mutableScatterSet8;
                    mutableScatterSet2 = mutableScatterSet10;
                }
                mutableScatterSet2.clear();
                Object[] objArr8 = mutableScatterSet9.elements;
                long[] jArr9 = mutableScatterSet9.metadata;
                int length3 = jArr9.length - 2;
                if (length3 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j4 = jArr9[i15];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length3)) >>> 31);
                            for (int i17 = 0; i17 < i16; i17++) {
                                if ((j4 & 255) < 128) {
                                    FocusTargetNode focusTargetNode4 = (FocusTargetNode) objArr8[(i15 << 3) + i17];
                                    if (focusTargetNode4.isAttached) {
                                        FocusStateImpl focusState = focusTargetNode4.getFocusState();
                                        focusTargetNode4.invalidateFocus$ui_release();
                                        if (focusState != focusTargetNode4.getFocusState() || mutableScatterSet11.contains(focusTargetNode4)) {
                                            FocusTraversalKt.refreshFocusEventNodes(focusTargetNode4);
                                        }
                                    }
                                }
                                j4 >>= 8;
                            }
                            if (i16 != 8) {
                            }
                        }
                        if (i15 != length3) {
                            i15++;
                        }
                    }
                }
                mutableScatterSet9.clear();
                mutableScatterSet11.clear();
                focusInvalidationManager.invalidateOwnerFocusState.invoke();
                if (!mutableScatterSet.isEmpty()) {
                    TsUtil.throwIllegalStateException("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!mutableScatterSet2.isEmpty()) {
                    TsUtil.throwIllegalStateException("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (mutableScatterSet9.isEmpty()) {
                    return Unit.INSTANCE;
                }
                TsUtil.throwIllegalStateException("Unprocessed FocusTarget nodes");
                throw null;
            case OffsetKt.Right /* 5 */:
                FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) this.receiver;
                if (focusOwnerImpl.rootFocusNode.getFocusState() == FocusStateImpl.Inactive) {
                    focusOwnerImpl.onClearFocusForOwner.invoke();
                }
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                View view = (View) this.receiver;
                if (Build.VERSION.SDK_INT >= 30) {
                    ViewCompatShims$Api30Impl.setImportantForContentCapture(view, 1);
                }
                ContentCaptureSession contentCaptureSession = ViewCompatShims$Api29Impl.getContentCaptureSession(view);
                if (contentCaptureSession == null) {
                    return null;
                }
                return new ContentCaptureSessionCompat(contentCaptureSession, view);
            case 7:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.receiver;
                if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
                    androidComposeView.clearFocus();
                }
                return Unit.INSTANCE;
            default:
                return ((AndroidComposeView) this.receiver).onFetchFocusRect();
        }
    }
}
